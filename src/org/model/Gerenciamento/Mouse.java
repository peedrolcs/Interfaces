package org.model.Gerenciamento;

public class Mouse implements DispositivoConectavel{

    private String tipoConexao;

    public Mouse(String tipoConexao) {
        this.tipoConexao = tipoConexao;
    }

    @Override
    public void conectar() {
        System.out.println("Mouse conectado via " + tipoConexao + ".");
    }

    @Override
    public void desconectar() {
        System.out.println("Mouse desconectado.");
    }

    @Override
    public String getTipo() {
        return "Mouse";
    }
}
