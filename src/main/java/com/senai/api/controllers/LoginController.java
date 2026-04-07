package com.senai.api.controllers;

import com.senai.api.dtos.LoginDto;
import com.senai.api.services.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final UsuarioService service;

    public LoginController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> login(@RequestBody LoginDto dto) {
        String resultado = service.realizarLogin(dto);

        if (resultado.equals("Obrigatorio")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email e senha são obrigatórios");
        } else if (resultado.equals("Sucesso")) {
            return ResponseEntity.status(HttpStatus.OK).body("Login realizado com sucesso");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Erro ao realizar login");
        }
    }
}