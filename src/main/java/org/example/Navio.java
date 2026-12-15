package org.example;

/****************************
 * Classe: Navio
 * Descrição: Classe base que representa um navio e suas partes no jogo.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Navio {
    private String nome;
    private int tamanho;
    private char simbolo;
    private Compartimento[] partes;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.simbolo = ' ';
        this.partes = new Compartimento[tamanho];
    }

    public Navio(int tamanho, char simbolo) {
        this.nome = "";
        this.tamanho = tamanho;
        this.simbolo = simbolo;
        this.partes = new Compartimento[tamanho];
    }

    public Navio() {
        this.nome = "";
        this.tamanho = 0;
        this.simbolo = ' ';
        this.partes = null;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public char getSimbolo() {
        return this.simbolo;
    }
}