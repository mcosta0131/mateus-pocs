package com.mapstructpoc.adapter.client.nuclea.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuplicataRequest {
    private String numeroControleCliente;
    private String segmentoEmpresa;
    private AvalistaRequest avalista;
}
