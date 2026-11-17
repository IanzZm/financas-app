package com.ian.financas.view;

import com.ian.financas.model.Transacao;

import java.util.List;

public class Visualizador {
    public static void relatorio(List<Transacao> list){
        for (Transacao linha : list) {
            System.out.println(linha);
        }
    }
}
