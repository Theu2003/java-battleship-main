package org.example;

/****************************
 * Classe: Compartimento
 * Descrição: Representa uma parte de um navio no tabuleiro.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Compartimento {
    private Navio navio;
    private int id;

    public Compartimento(Navio nv, int id) {
        this.navio = nv;
        this.id = id;
    }

    public Navio getNavio() {
        return this.navio;
    }

    public int getId() {
        return this.id;
    }

}