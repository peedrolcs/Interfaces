package org.model.Notificações;

public class EmailNotificacao implements Notificavel{

    private String enderecoEmail;

    public EmailNotificacao(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando E-MAIL para " + enderecoEmail + "...");
        System.out.println("Assunto: Notificação Importante");
        System.out.println("Mensagem: " + mensagem);
        System.out.println("E-mail enviado com sucesso!\n");
    }
}
