package org.principal;

import org.model.Leitor.*;

public class Main_Leitor {
    public static void main(String[] args) {
        ProcessadorArquivos processador = new ProcessadorArquivos();

        LeitorArquivo leitorTXT = new LeitorTXT();
        LeitorArquivo leitorCSV = new LeitorCSV();
        LeitorArquivo leitorJSON = new LeitorJSON();

        processador.processar(leitorTXT, "documentos/arquivo.txt");
        processador.processar(leitorCSV, "dados/clientes.csv");
        processador.processar(leitorJSON, "configuracoes/usuario.json");
    }
}
