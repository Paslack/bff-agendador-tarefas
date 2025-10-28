package com.phc.bff_agendador_tarefas.infra.client;

import com.phc.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.phc.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.phc.bff_agendador_tarefas.infra.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}", configuration = FeignConfig.class)
public interface TarefasClient {

    @PostMapping
    TarefasDTOResponse gravarTarefas(@RequestHeader("Authorization") String token, @RequestBody TarefasDTORequest tarefasDTORequest);

    @GetMapping("/eventos")
    List<TarefasDTOResponse> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefasDTOResponse> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);


    @DeleteMapping
    void deletarTarefaPorId(@RequestParam("id") String id, @RequestHeader("Authorization") String token);


    @PatchMapping
    TarefasDTOResponse alterarStatusTarefa(@RequestParam("status") StatusNotificacaoEnum status, @RequestParam("id") String idTarefa, @RequestHeader("Authorization") String token);


    @PutMapping
    TarefasDTOResponse updateDeTarefas(@RequestBody TarefasDTORequest tarefasDTORequest, @RequestParam("id") String id, @RequestHeader("Authorization") String token);
}