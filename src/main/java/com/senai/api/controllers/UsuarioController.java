package com.senai.api.controllers;

import com.senai.api.dtos.RespostaUsuarioDto;
import com.senai.api.dtos.TrocaSenhaDto;
import com.senai.api.dtos.UsuarioDto;
import com.senai.api.entities.UsuarioEntity;
import com.senai.api.services.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/usuario")
    public ResponseEntity<String> cadastrar(@RequestBody UsuarioDto dto) {
        System.out.println("controller dto=" + dto.getLogin());
        return service.cadastrar(dto) ? ResponseEntity.ok("Cadastrado com sucesso") : ResponseEntity.badRequest().body("Login já existe");
        //muda pra if
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioEntity>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/usuario/{cpf}")
    public ResponseEntity<Object> buscar(@PathVariable String cpf) {
        UsuarioEntity u = service.buscarPorCpf(cpf);
        if (u == null) return ResponseEntity.status(404).body("Usuário não encontrado");

        RespostaUsuarioDto res = new RespostaUsuarioDto();
        res.setCpf(u.getCpf());
        res.setNome(u.getNome());
        res.setLogin(u.getLogin());
        return ResponseEntity.ok(res);
    }

    @PutMapping("/usuario/{cpf}")
    public ResponseEntity<String> atualizar(@PathVariable String cpf, @RequestBody UsuarioDto dto) {
        return service.atualizar(cpf, dto) ? ResponseEntity.ok("Atualizado com sucesso") : ResponseEntity.badRequest().body("Erro ao atualizar (Login duplicado ou CPF não existe)");
    }

    @DeleteMapping("/usuario/{cpf}")
    public ResponseEntity<String> remover(@PathVariable String cpf) {
        return service.remover(cpf) ? ResponseEntity.ok("Removido com sucesso") : ResponseEntity.status(404).body("Usuário não encontrado");
    }

    @PutMapping("/usuario/senha/{login}")
    public ResponseEntity<String> trocarSenha(@PathVariable String login, @RequestBody TrocaSenhaDto dto) {
        String resultado = service.trocarSenha(login, dto);

        if (resultado.equals("OBRIGATORIO")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Senha atual e nova senha é obrigatorio");
        } else if (resultado.equals("CURTA")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: a nova senha deve ter pelo menos 8 caracteres");
        } else if (resultado.equals("SENHA_INCORRETA")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Erro: senha atual incorreta");
        } else if (resultado.equals("CONFIRMACAO_ERRO")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: as senhas novas não conferem");
        } else {
            return ResponseEntity.ok("Senha alterada com sucesso");
        }
    }
}