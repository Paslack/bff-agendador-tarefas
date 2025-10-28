package com.phc.bff_agendador_tarefas.controller;

import com.phc.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.phc.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.phc.bff_agendador_tarefas.business.service.TarefasService;
import com.phc.bff_agendador_tarefas.infra.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@Tag(name = "Tarefas", description = "Agendador de Tarefas")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {

    private final TarefasService tarefasService;

    public TarefasController(TarefasService tarefasService) {
        this.tarefasService = tarefasService;
    }

    @PostMapping
    @Operation(summary = "Gravar Tarefa", description = "Grava as tarefas do usuário")
    @ApiResponse(responseCode = "200", description = "Tarefa agendada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefasDTOResponse> gravarTarefas(@RequestHeader(value = "Authorization", required = false) String token,
                                                            @RequestBody TarefasDTORequest tarefasDTORequest) {
        return ResponseEntity.ok(tarefasService.gravarTarefas(token, tarefasDTORequest));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Buscar Tarefas por Período", description = "Busca as tarefas cadastradas por um determinado período")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TarefasDTOResponse>> buscarTarefasPorPeriodo(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
                                                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
                                                                            @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token));
    }

    @GetMapping
    @Operation(summary = "Buscar Tarefas por Email", description = "Busca as listas de tarefas cadastradas utilizando o email do usuário")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas ")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "403", description = "Email ID não encontrada")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TarefasDTOResponse>> buscarTarefasPorEmail(@RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasPorEmail(token));
    }

    @DeleteMapping
    @Operation(summary = "Apagar Tarefa por ID", description = "Apaga uma lista de tarefa utilizando o ID da tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa apagada com sucesso")
    @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa ID não encontrada")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<Void> deletarTarefaPorId(@RequestParam("id") String id, @RequestHeader(value = "Authorization", required = false) String token) {
        tarefasService.deleteTarefaPorId(id, token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Atualizar Status da Tarefa", description = "Atualiza o STATUS de uma tarefa na agenda")
    @ApiResponse(responseCode = "200", description = "Status da Tarefa atualizado com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa ID não encontrada")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefasDTOResponse> alterarStatusTarefa(@RequestParam("status") StatusNotificacaoEnum status,
                                                                  @RequestParam("id") String idTarefa,
                                                                  @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.alterarStatus(status, idTarefa, token));
    }

    @PutMapping
    @Operation(summary = "Atualizar Tarefa", description = "Atualiza os dado da tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa ID não encontrada")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TarefasDTOResponse> updateDeTarefas(@RequestBody TarefasDTORequest tarefasDTORequest,
                                                              @RequestParam("id") String id,
                                                              @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.updateTarefas(tarefasDTORequest, id, token));
    }
}
