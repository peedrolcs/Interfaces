package org.principal;

import org.model.Sistema.*;

public class Main_Sistema {
    public static void main(String[] args) {
        LojaVirtual loja = new LojaVirtual();

        MetodoPagamento cartao = new CartaoCredito("João Silva", 1000.0);
        MetodoPagamento paypal = new PayPal("joao@email.com", "12345");
        MetodoPagamento boleto = new Boleto();

        loja.processarCompra(250.0, cartao);
        loja.processarCompra(120.0, paypal);
        loja.processarCompra(500.0, boleto);
        loja.processarCompra(900.0, cartao);
    }
}