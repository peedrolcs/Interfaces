package org.model.Gerenciamento;

public interface DispositivoConectavel {
    void conectar();
    void desconectar();
    String getTipo();
}
