package com.phc.bff_agendador_tarefas.business.service;

import com.phc.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.phc.bff_agendador_tarefas.infra.client.EmailClient;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final EmailClient emailClient;

    public EmailService(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public void enviarEmail(TarefasDTOResponse tarefasDTOResponse) {
        emailClient.enviarEmail(tarefasDTOResponse);
    }
}
