package org.model.Gerenciamento;

public class Impressora implements DispositivoConectavel{

    private String marca;

    public Impressora(String marca) {
        this.marca = marca;
    }

    @Override
    public void conectar() {
        System.out.println("Impressora " + marca + " conectada à rede.");
    }

    @Override
    public void desconectar() {
        System.out.println("Impressora " + marca + " desconectada da rede.");
    }

    @Override
    public String getTipo() {
        return "Impressora";
    }
}
