package com.mapstructpoc.adapter.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuplicataDTO {
    private String numeroControleCliente;
    private String segmentoEmpresa;
    private AvalistaDTO avalistas;
}
