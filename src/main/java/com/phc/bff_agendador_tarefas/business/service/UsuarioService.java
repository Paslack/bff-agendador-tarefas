package com.phc.bff_agendador_tarefas.business.service;

import com.phc.bff_agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.in.LoginRequestDTO;
import com.phc.bff_agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.out.EnderecoDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.TelefoneDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.UsuarioDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.ViaCepDTOResponse;
import com.phc.bff_agendador_tarefas.infra.client.UsuarioClient;
import org.springframework.stereotype.Service;


@Service
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioService(UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }

    public UsuarioDTOResponse salvarUsuario(UsuarioDTORequest usuarioDTORequest) {
        return usuarioClient.salvarUsuario(usuarioDTORequest);
    }

    public String loginUsuario(LoginRequestDTO loginRequestDTO) {
        return usuarioClient.login(loginRequestDTO);
    }

    public void deletarUsuarioPorEmail(String email, String token) {
        usuarioClient.deletarUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse atualizaDadosUsuario(String token, UsuarioDTORequest dto) {
        return usuarioClient.atualizaDadosUsuario(token, dto);
    }

    public EnderecoDTOResponse atualizarDadosEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {
        return usuarioClient.atualizaDadosEndereco(idEndereco, enderecoDTO, token);
    }

    public TelefoneDTOResponse atualizarDadosTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token) {
        return usuarioClient.atualizaDadosTelefone(idTelefone, telefoneDTO, token);
    }

    public EnderecoDTOResponse cadastroEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return usuarioClient.cadastroEndereco(token, enderecoDTO);
    }

    public TelefoneDTOResponse cadastroTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return usuarioClient.cadastroTelefone(token, telefoneDTO);
    }

    public ViaCepDTOResponse buscarEnderecoPorCep(String cep) {
        return usuarioClient.buscarDadosCep(cep);
    }
}
