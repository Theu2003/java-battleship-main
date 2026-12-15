package org.example;

/****************************
 * Classe: Submarino
 * Descrição: Representa um navio do tipo submarino.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Submarino extends Navio {
    public Submarino(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public Submarino() {
        super();
    }

    public Submarino(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
