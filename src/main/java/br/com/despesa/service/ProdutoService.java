package br.com.despesa.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.despesa.dto.ProdutoDTO;
import br.com.despesa.entity.Produto;
import br.com.despesa.mapper.ProdutoMapper;
import br.com.despesa.repositoy.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {
	
	@Autowired
    private ProdutoRepository repository;
	
	@Autowired
    private ProdutoMapper mapper;

    public List<ProdutoDTO> buscarTodos() {
        return repository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProdutoDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public ProdutoDTO salvar(ProdutoDTO dto) {
        Produto produto = mapper.toEntity(dto);
        Produto salvo = repository.save(produto);
        return mapper.toDTO(salvo);
    }

    public ProdutoDTO atualizar(Long id, ProdutoDTO dto) {
        Produto existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        dto.setId(id);
        Produto atualizado = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(atualizado));
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }

}
