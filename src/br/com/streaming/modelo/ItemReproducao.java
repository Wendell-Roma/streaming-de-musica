package br.com.streaming.modelo;

// Entrega CP6

import br.com.streaming.servico.Reproduzivel;

public abstract class ItemReproducao implements Reproduzivel {

    protected String nome;
    protected String descricao;

    public ItemReproducao(String nome, String descricao) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        this.nome = nome.trim();
        this.descricao = (descricao == null) ? "Sem descricao" : descricao;
    }

    @Override
    public void pausar() {
        System.out.println("[Pausado]: " + nome);
    }

    @Override
    public void parar() {
        System.out.println("[Parado]: " + nome);
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() { return descricao; }

    public void setDescricao(String descricao) {
        this.descricao = (descricao == null) ? "Sem descricao" : descricao;
    }

    @Override
    public String toString() {
        return String.format("ItemReproducao{nome='%s'}", nome);
    }
}