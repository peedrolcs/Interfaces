package org.model.Sistema;

public interface MetodoPagamento {
    boolean pagar(double valor);
    String getNome();
}
