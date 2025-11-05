package org.model.Notificações;

public class PushNotificacao implements Notificavel{

    private String nomeAplicativo;

    public PushNotificacao(String nomeAplicativo) {
        this.nomeAplicativo = nomeAplicativo;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando NOTIFICAÇÃO PUSH pelo aplicativo " + nomeAplicativo + "...");
        System.out.println("Mensagem: " + mensagem);
        System.out.println("Notificação push enviada com sucesso!\n");
    }
}
