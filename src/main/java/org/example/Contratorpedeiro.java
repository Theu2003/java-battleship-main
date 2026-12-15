package org.example;

/****************************
 * Classe: Contratorpedeiro
 * Descrição: Representa um navio do tipo contratorpedeiro.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Contratorpedeiro extends Navio {
    public Contratorpedeiro(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public Contratorpedeiro() {
        super();
    }

    public Contratorpedeiro(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
