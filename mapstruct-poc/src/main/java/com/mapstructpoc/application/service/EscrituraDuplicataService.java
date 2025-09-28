package com.mapstructpoc.application.service;

import com.mapstructpoc.adapter.client.nuclea.request.DuplicataRequest;
import com.mapstructpoc.adapter.controller.dto.DuplicataDTO;
import com.mapstructpoc.adapter.mapper.DuplicataMapper;
import com.mapstructpoc.domain.DuplicataDomain;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Slf4j
@Service
@RequiredArgsConstructor
public class EscrituraDuplicataService {

    private final DuplicataMapper duplicataMapper;
    private final Executor taskExecutor;

    public void processarDuplicata(DuplicataDTO duplicataDTO) {
        // Executa os mappers em paralelo
        CompletableFuture<DuplicataDomain> domainFuture = executeToDomainMapping(duplicataDTO);
        CompletableFuture<DuplicataDTO> dtoFuture = executeToDTOMapping(domainFuture);
        CompletableFuture<DuplicataRequest> requestFuture = executeToRequestMapping(domainFuture);

        // Aguarda a conclusão de todas as tarefas
        waitForAllMappings(domainFuture, dtoFuture, requestFuture);
        
        // Log do resultado
        logMappingResults(domainFuture, dtoFuture, requestFuture);
    }

    private CompletableFuture<DuplicataDomain> executeToDomainMapping(DuplicataDTO duplicataDTO) {
        return CompletableFuture.supplyAsync(
            () -> duplicataMapper.toDomain(duplicataDTO),
            taskExecutor
        );
    }

    private CompletableFuture<DuplicataDTO> executeToDTOMapping(CompletableFuture<DuplicataDomain> domainFuture) {
        return domainFuture.thenApplyAsync(
            duplicataMapper::toDTO,
            taskExecutor
        );
    }

    private CompletableFuture<DuplicataRequest> executeToRequestMapping(CompletableFuture<DuplicataDomain> domainFuture) {
        return domainFuture.thenApplyAsync(
            duplicataMapper::toRequest,
            taskExecutor
        );
    }

    private void waitForAllMappings(CompletableFuture<?>... futures) {
        CompletableFuture.allOf(futures).join();
    }

    private void logMappingResults(CompletableFuture<DuplicataDomain> domainFuture, 
                                 CompletableFuture<DuplicataDTO> dtoFuture, 
                                 CompletableFuture<DuplicataRequest> requestFuture) {
        try {
            DuplicataDomain domain = domainFuture.getNow(null);
            DuplicataDTO dtoMapped = dtoFuture.getNow(null);
            DuplicataRequest request = requestFuture.getNow(null);
            
            log.info("Mapeamentos concluídos - Domain: {}, DTO: {}, Request: {}",
                    domain != null, dtoMapped != null, request != null);
        } catch (Exception e) {
            log.error("Erro ao processar mapeamentos: {}", e.getMessage(), e);
        }
    }
}
