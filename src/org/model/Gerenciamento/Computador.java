package org.model.Gerenciamento;

public class Computador {

    public void conectarDispositivo(DispositivoConectavel dispositivo) {
        System.out.println("\n>>> Conectando " + dispositivo.getTipo() + "...");
        dispositivo.conectar();
        System.out.println(dispositivo.getTipo() + " conectado com sucesso!");
    }

    public void desconectarDispositivo(DispositivoConectavel dispositivo) {
        System.out.println("\n>>> Desconectando " + dispositivo.getTipo() + "...");
        dispositivo.desconectar();
        System.out.println(dispositivo.getTipo() + " desconectado com sucesso!");
    }
}

