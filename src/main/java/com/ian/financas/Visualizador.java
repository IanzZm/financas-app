package com.ian.financas;

import java.util.List;

public class Visualizador {
    public static void relatorio(List<Transacao> list){
        for (Transacao linha : list) {
            System.out.println(linha);
        }
    }
}
