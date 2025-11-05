package org.principal;

import org.model.Notificações.*;

public class Main_Notificacoes {
    public static void main(String[] args) {
        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();

        Notificavel email = new EmailNotificacao("usuario@exemplo.com");
        Notificavel sms = new SMSNotificacao("+55 11 99999-8888");
        Notificavel push = new PushNotificacao("MeuApp");

        gerenciador.enviar(email, "Seu pedido foi confirmado!");
        gerenciador.enviar(sms, "Código de verificação: 123456");
        gerenciador.enviar(push, "Você tem uma nova mensagem no aplicativo!");
    }
}
