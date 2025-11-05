package org.model.Sistema;

public class CartaoCredito implements MetodoPagamento{

    private String nomeTitular;
    private double limiteDisponivel;

    public CartaoCredito(String nomeTitular, double limiteDisponivel) {
        this.nomeTitular = nomeTitular;
        this.limiteDisponivel = limiteDisponivel;
    }

    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento com Cartão de Crédito...");
        if (valor <= limiteDisponivel) {
            limiteDisponivel -= valor;
            System.out.println("Pagamento aprovado! Novo limite: R$ " + limiteDisponivel);
            return true;
        } else {
            System.out.println("Pagamento recusado! Limite insuficiente.");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "Cartão de Crédito (" + nomeTitular + ")";
    }
}
