package com.mapstructpoc.adapter.client.nuclea.request;

import com.mapstructpoc.adapter.controller.enums.TipoAval;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvalistaRequest {
    private String nomeOuRazaoSocialAvalista;
    private String cpfOuCnpjAvalista;
    private TipoAval tipoAval;
    private String bairroAvalista;
}
