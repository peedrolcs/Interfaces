package org.model.Sistema;

public class PayPal implements MetodoPagamento{

    private String emailUsuario;
    private String senha;

    public PayPal(String emailUsuario, String senha) {
        this.emailUsuario = emailUsuario;
        this.senha = senha;
    }

    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento com PayPal...");
        // Simulando autenticação
        if (autenticar()) {
            System.out.println("Autenticação bem-sucedida. Transferindo R$ " + valor + "...");
            return true;
        } else {
            System.out.println("Falha na autenticação. Pagamento não realizado.");
            return false;
        }
    }

    private boolean autenticar() {
        // Simulação simples de autenticação
        return senha.equals("12345");
    }

    @Override
    public String getNome() {
        return "PayPal (" + emailUsuario + ")";
    }
}

