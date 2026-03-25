package com.yindula.cadastrarusuario.exception;

public class TelefoneJaCadastradoException extends RuntimeException {
    public TelefoneJaCadastradoException(String telefone) {
        super("Telefone já cadastrado: " + telefone);
    }
}
