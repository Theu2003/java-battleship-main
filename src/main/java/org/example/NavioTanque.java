package org.example;

/****************************
 * Classe: NavioTanque
 * Descrição: Representa um navio do tipo navio-tanque.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class NavioTanque extends Navio {
    public NavioTanque(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public NavioTanque() {
        super();
    }

    public NavioTanque(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
