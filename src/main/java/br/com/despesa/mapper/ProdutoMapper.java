package br.com.despesa.mapper;

import org.mapstruct.Mapper;

import br.com.despesa.dto.ProdutoDTO;
import br.com.despesa.entity.Produto;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {
    ProdutoDTO toDTO(Produto produto);
    Produto toEntity(ProdutoDTO dto);
}
