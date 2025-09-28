package com.mapstructpoc.adapter.controller;

import com.mapstructpoc.adapter.controller.dto.DuplicataDTO;
import com.mapstructpoc.application.service.EscrituraDuplicataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/duplicatas")
public class DuplicataController {

    private final EscrituraDuplicataService escrituraDuplicataService;

    @PostMapping
    public ResponseEntity<Void> receberDuplicata(@RequestBody DuplicataDTO duplicataDTO) {
        escrituraDuplicataService.processarDuplicata(duplicataDTO);
        return ResponseEntity.ok().build();
    }
}
