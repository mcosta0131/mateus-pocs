package com.mapstructpoc.adapter.mapper;

import com.mapstructpoc.adapter.client.nuclea.request.AvalistaRequest;
import com.mapstructpoc.adapter.controller.dto.AvalistaDTO;
import com.mapstructpoc.adapter.controller.enums.TipoAval;
import com.mapstructpoc.domain.AvalistaDomain;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface AvalistaMapper {

    // DTO -> Domain (enum -> String)
    @Mapping(target = "nomeOuRazaoSocialAvalista", source = "nomeAvalista")
    @Mapping(target = "tipoAval", source = "tipoAval", qualifiedByName = "enumToString")
    AvalistaDomain toDomain(AvalistaDTO dto);

    // Domain -> DTO (String -> enum)
    @Mapping(target = "nomeAvalista", source = "nomeOuRazaoSocialAvalista")
    @Mapping(target = "tipoAval", source = "tipoAval", qualifiedByName = "stringToEnum")
    AvalistaDTO toDTO(AvalistaDomain domain);

    // Domain -> Request (String -> enum)
    @Mapping(target = "tipoAval", source = "tipoAval", qualifiedByName = "stringToEnum")
    AvalistaRequest toRequest(AvalistaDomain domain);

    /* ================== Conversores específicos ================== */

    @Named("enumToString")
    public static String enumToString(TipoAval e) {
        return e != null ? e.name() : null;
    }

    @Named("stringToEnum")
    public static TipoAval stringToEnum(String s) {
        return (s != null && !s.isBlank()) ? TipoAval.valueOf(s) : null;
    }
}
