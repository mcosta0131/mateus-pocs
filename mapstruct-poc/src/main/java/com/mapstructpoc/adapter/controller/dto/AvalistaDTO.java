package com.mapstructpoc.adapter.controller.dto;

import com.mapstructpoc.adapter.controller.enums.TipoAval;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvalistaDTO {
    private String nomeAvalista;
    private String cpfOuCnpjAvalista;
    private TipoAval tipoAval;
    private String bairroAvalista;
}
