package com.phc.bff_agendador_tarefas.infra.config;

import com.phc.bff_agendador_tarefas.infra.exceptions.BusinessException;
import com.phc.bff_agendador_tarefas.infra.exceptions.ConflictException;
import com.phc.bff_agendador_tarefas.infra.exceptions.IllegalArgumentException;
import com.phc.bff_agendador_tarefas.infra.exceptions.ResourceNotFoundException;
import com.phc.bff_agendador_tarefas.infra.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class FeignError implements ErrorDecoder {


    @Override
    public Exception decode(String s, Response response) {

        String mensagemErro = messagemErro(response);

        switch (response.status()) {
            case 409:
                return new ConflictException("Erro: " + mensagemErro);

            case 403:
                return new ResourceNotFoundException("Erro: " + mensagemErro);

            case 401:
                return new UnauthorizedException("Erro: " + mensagemErro);

            case 400:
                return new IllegalArgumentException("Erro: " + mensagemErro);
            default:
                return new BusinessException("Erro: " + mensagemErro);

        }
    }

    private String messagemErro(Response response) {
        try {
            if (Objects.isNull(response.body())) {
                return "";
            }
            return new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
