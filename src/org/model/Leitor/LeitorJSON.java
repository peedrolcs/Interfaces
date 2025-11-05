package org.model.Leitor;

public class LeitorJSON implements LeitorArquivo{

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo JSON: " + caminhoArquivo);
        System.out.println("Conteúdo simulado:");
        System.out.println("{");
        System.out.println("  \"nome\": \"João\",");
        System.out.println("  \"idade\": 25,");
        System.out.println("  \"cidade\": \"São Paulo\"");
        System.out.println("}\n");
    }

    @Override
    public String getFormato() {
        return "JSON";
    }
}

