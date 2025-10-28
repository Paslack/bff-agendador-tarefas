package com.phc.bff_agendador_tarefas.business.service;

import com.phc.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.phc.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.phc.bff_agendador_tarefas.infra.client.TarefasClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefasService {
    private final TarefasClient tarefasClient;

    public TarefasService(TarefasClient tarefasClient) {
        this.tarefasClient = tarefasClient;
    }

    public TarefasDTOResponse gravarTarefas(String token, TarefasDTORequest tarefasDTORequest) {
        return tarefasClient.gravarTarefas(token, tarefasDTORequest);
    }

    public List<TarefasDTOResponse> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal, String token) {
        return tarefasClient.buscarTarefasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefasDTOResponse> buscarTarefasPorEmail(String token) {
        return tarefasClient.buscarTarefasPorEmail(token);
    }

    public void deleteTarefaPorId(String id, String token) {
        tarefasClient.deletarTarefaPorId(id, token);
    }

    public TarefasDTOResponse alterarStatus(StatusNotificacaoEnum status, String idTarefa, String token) {
        return tarefasClient.alterarStatusTarefa(status, idTarefa, token);
    }

    public TarefasDTOResponse updateTarefas(TarefasDTORequest tarefasDTORequest, String id, String token) {
        return tarefasClient.updateDeTarefas(tarefasDTORequest, id, token);
    }
}
