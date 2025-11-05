package org.principal;

import org.model.Gerenciamento.*;

public class Main_Gerenciamento {
    public static void main(String[] args) {
        Computador pc = new Computador();

        DispositivoConectavel teclado = new Teclado("Logitech K120");
        DispositivoConectavel mouse = new Mouse("Bluetooth");
        DispositivoConectavel impressora = new Impressora("HP DeskJet 2700");

        // Conectando dispositivos
        pc.conectarDispositivo(teclado);
        pc.conectarDispositivo(mouse);
        pc.conectarDispositivo(impressora);

        // Desconectando dispositivos
        pc.desconectarDispositivo(mouse);
        pc.desconectarDispositivo(impressora);
        pc.desconectarDispositivo(teclado);
    }
}
