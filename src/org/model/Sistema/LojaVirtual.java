package org.model.Sistema;

public class LojaVirtual {

    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("\n=== Processando compra ===");
        System.out.println("Método de pagamento: " + metodo.getNome());
        boolean sucesso = metodo.pagar(valor);
        if (sucesso) {
            System.out.println("Compra de R$ " + valor + " processada com sucesso!\n");
        } else {
            System.out.println("Falha ao processar a compra.\n");
        }
    }
}

