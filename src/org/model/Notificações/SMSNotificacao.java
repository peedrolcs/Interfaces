package org.model.Notificações;

public class SMSNotificacao implements Notificavel{

    private String numeroTelefone;

    public SMSNotificacao(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando SMS para o número " + numeroTelefone + "...");
        System.out.println("Mensagem: " + mensagem);
        System.out.println("SMS enviado com sucesso!\n");
    }
}

