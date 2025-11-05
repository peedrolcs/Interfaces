package org.model.Leitor;

public class LeitorTXT implements LeitorArquivo{

    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo TXT: " + caminhoArquivo);
        System.out.println("Conteúdo simulado:");
        System.out.println("Olá, este é um arquivo de texto simples.\n");
    }

    @Override
    public String getFormato() {
        return "TXT";
    }
}

