package org.model.Leitor;

public class ProcessadorArquivos {

    public void processar(LeitorArquivo leitor, String caminho) {
        System.out.println("=== Iniciando leitura de arquivo (" + leitor.getFormato() + ") ===");
        leitor.lerArquivo(caminho);
        System.out.println("Leitura concluída para o formato: " + leitor.getFormato() + "\n");
    }
}
