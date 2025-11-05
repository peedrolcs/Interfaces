package org.model.Leitor;

public class LeitorCSV implements LeitorArquivo{

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo CSV: " + caminhoArquivo);
        System.out.println("Cabeçalho: Nome, Idade, Cidade");
        System.out.println("Linha 1: João, 25, São Paulo");
        System.out.println("Linha 2: Maria, 30, Rio de Janeiro");
        System.out.println("Linha 3: Pedro, 22, Curitiba\n");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }
}
