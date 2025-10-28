package com.phc.bff_agendador_tarefas.infra.client;

import com.phc.bff_agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.in.LoginRequestDTO;
import com.phc.bff_agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.phc.bff_agendador_tarefas.business.dto.out.EnderecoDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.TelefoneDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.UsuarioDTOResponse;
import com.phc.bff_agendador_tarefas.business.dto.out.ViaCepDTOResponse;
import com.phc.bff_agendador_tarefas.infra.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}", configuration = FeignConfig.class)
public interface UsuarioClient {

    @PostMapping
    UsuarioDTOResponse salvarUsuario(@RequestBody UsuarioDTORequest usuarioDTORequest);

    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO loginRequestDTO);

    @GetMapping
    UsuarioDTOResponse buscarUsuarioPorEmail(@RequestParam("email") String email, @RequestHeader("Authorization") String token);


    @DeleteMapping("/{email}")
    void deletarUsuarioPorEmail(@PathVariable String email, @RequestHeader("Authorization") String token);


    @PutMapping
    UsuarioDTOResponse atualizaDadosUsuario(@RequestHeader("Authorization") String token, @RequestBody UsuarioDTORequest usuarioDTORequest);


    @PutMapping("/endereco")
    EnderecoDTOResponse atualizaDadosEndereco(@RequestParam Long id, @RequestBody EnderecoDTORequest enderecoDTORequest, @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTOResponse atualizaDadosTelefone(@RequestParam Long id, @RequestBody TelefoneDTORequest telefoneDTORequest,
                                              @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTOResponse cadastroEndereco(@RequestHeader("Authorization") String token, @RequestBody EnderecoDTORequest enderecoDTORequest);

    @PostMapping("/telefone")
    TelefoneDTOResponse cadastroTelefone(@RequestHeader("Authorization") String token, @RequestBody TelefoneDTORequest telefoneDTORequest);

    @GetMapping("/endereco/{cep}")
    ViaCepDTOResponse buscarDadosCep(@PathVariable("cep") String cep);
}