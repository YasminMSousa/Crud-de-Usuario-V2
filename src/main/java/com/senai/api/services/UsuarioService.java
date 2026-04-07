package com.senai.api.services;

import com.senai.api.dtos.LoginDto;
import com.senai.api.dtos.TrocaSenhaDto;
import com.senai.api.dtos.UsuarioDto;
import com.senai.api.entities.UsuarioEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {
    private final List<UsuarioEntity> listaUsuario = new ArrayList<>();

    public boolean cadastrar(UsuarioDto dto) {
        for (UsuarioEntity u : listaUsuario) {
            if (u.getLogin().equalsIgnoreCase(dto.getLogin())) {
                return false;
            }
        }
        System.out.println("login=" + dto.getLogin());
        //UsuarioEntity novo = new UsuarioEntity(dto.getCpf(), dto.getNome(), dto.getLogin(), dto.getSenha());
        //maneira zigzag mas funciona

        UsuarioEntity novo = new UsuarioEntity();
        novo.setCpf(dto.getCpf());
        novo.setLogin(dto.getLogin());
        novo.setNome(dto.getNome());
        novo.setSenha(dto.getSenha());
        System.out.println("entity login=" + novo.getLogin());
        listaUsuario.add(novo);
        return true;
    }

    public List<UsuarioEntity> listar() {
        return listaUsuario;
    }

    public UsuarioEntity buscarPorCpf(String cpf) {
        for (UsuarioEntity u : listaUsuario) {
            if (u.getCpf().equals(cpf)) return u;
        }
        return null;
    }

    public boolean atualizar(String cpf, UsuarioDto dto) {
        UsuarioEntity usuario = buscarPorCpf(cpf);
        if (usuario == null) return false;

        for (UsuarioEntity u : listaUsuario) {
            if (u.getLogin().equalsIgnoreCase(dto.getLogin()) && !u.getCpf().equals(cpf)) {
                return false;
            }
        }
        usuario.setNome(dto.getNome());
        usuario.setLogin(dto.getLogin());
        return true;
    }

    public boolean remover(String cpf) {
        return listaUsuario.removeIf(u -> u.getCpf().equals(cpf));
    }

    public String realizarLogin(LoginDto loginDto) {
        if (loginDto.getLogin() == null || loginDto.getSenha() == null ||
                loginDto.getLogin().isEmpty() || loginDto.getSenha().isEmpty()) {
            return "Obrigatorio";
        }

        for (UsuarioEntity u : listaUsuario) {
            if (u.getLogin().equals(loginDto.getLogin()) && u.getSenha().equals(loginDto.getSenha())) {
                return "Sucesso";
            }
        }
        return "Invalido";
    }

    public String trocarSenha(String login, TrocaSenhaDto dto) {
        if (dto.getSenhaAtual() == null || dto.getSenhaNova() == null) return "Obrigatorio";

        UsuarioEntity usuario = null;
        for (UsuarioEntity u : listaUsuario) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                usuario = u;
                break;
            }
        }

        if (usuario == null || !usuario.getSenha().equals(dto.getSenhaAtual())) return "Senha_Incorreta";
        if (!dto.getSenhaNova().equals(dto.getSenhaNovaConfirmacao())) return "Confirmação";
        if (dto.getSenhaNova().length() < 8) return "Senha_muito_curta";

        usuario.setSenha(dto.getSenhaNova());
        return "Ok";
    }
}
