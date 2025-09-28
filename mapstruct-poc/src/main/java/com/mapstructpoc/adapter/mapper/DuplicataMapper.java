package com.mapstructpoc.adapter.mapper;

import com.mapstructpoc.adapter.client.nuclea.request.DuplicataRequest;
import com.mapstructpoc.adapter.controller.dto.DuplicataDTO;
import com.mapstructpoc.domain.DuplicataDomain;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DuplicataMapper {

    private final AvalistaMapper avalistaMapper;


    public DuplicataDomain toDomain(DuplicataDTO dto) {
        return DuplicataDomain.builder()
                .numeroControleCliente(dto.getNumeroControleCliente())
                .segmentoEmpresa(dto.getSegmentoEmpresa())
                .avalista(avalistaMapper.toDomain(dto.getAvalistas()))
                .build();

    }

    public DuplicataDTO toDTO(DuplicataDomain domain) {
        return DuplicataDTO.builder()
                .numeroControleCliente(domain.getNumeroControleCliente())
                .segmentoEmpresa(domain.getSegmentoEmpresa())
                .avalistas(avalistaMapper.toDTO(domain.getAvalista()))
                .build();
    }

    public DuplicataRequest toRequest(DuplicataDomain domain) {
        return DuplicataRequest.builder()
                .numeroControleCliente(domain.getNumeroControleCliente())
                .segmentoEmpresa(domain.getSegmentoEmpresa())
                .avalista(avalistaMapper.toRequest(domain.getAvalista()))
                .build();
    }
}
