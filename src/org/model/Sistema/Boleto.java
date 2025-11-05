package org.model.Sistema;

public class Boleto implements MetodoPagamento{

    private String codigoBarras;
    private boolean pago;

    @Override
    public boolean pagar(double valor) {
        codigoBarras = gerarCodigoBarras();
        pago = false; // pagamento pendente
        System.out.println("Boleto gerado no valor de R$ " + valor);
        System.out.println("Código de barras: " + codigoBarras);
        System.out.println("Pagamento pendente (aguardando compensação).");
        return true; // Considera como processado (mas não compensado)
    }

    private String gerarCodigoBarras() {
        return "23790.12345 60000.987654 32100.123456 1 12340000012345";
    }

    @Override
    public String getNome() {
        return "Boleto Bancário";
    }
}
