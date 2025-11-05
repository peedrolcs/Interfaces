package org.model.Gerenciamento;

public class Teclado implements DispositivoConectavel{
    private String modelo;

    public Teclado(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void conectar() {
        System.out.println("Teclado " + modelo + " conectado via USB.");
    }

    @Override
    public void desconectar() {
        System.out.println("Teclado " + modelo + " desconectado.");
    }

    @Override
    public String getTipo() {
        return "Teclado";
    }
}

