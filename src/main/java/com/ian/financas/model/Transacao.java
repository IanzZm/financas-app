package com.ian.financas.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table (name = "transacao")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nome;
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private TipoTransacao tipo;

    @Column (name="data_transacao")
    private LocalDate data;

    @Enumerated(EnumType.STRING)
    private CategoriaTransacao categoria;

    public Transacao() {
    }

    public Transacao(String nomeRecebido, BigDecimal valorRecebido, TipoTransacao tipoRecebido, LocalDate dataRecebida, CategoriaTransacao categoriaRecebida) {
        nome = nomeRecebido;
        valor = valorRecebido;
        tipo = tipoRecebido;
        data = dataRecebida;
        categoria = categoriaRecebida;

    }


    public int getId() {
        return id;
    }

    public CategoriaTransacao getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaTransacao categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "ID:" + id + ",Nome: " + nome + ", Valor: " + valor + ", Data: " + data + ", Categoria: " + categoria + ", Tipo: " + tipo;

    }
}
