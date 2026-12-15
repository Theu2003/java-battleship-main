package org.example;

/****************************
 * Classe: PortaAviao
 * Descrição: Representa um navio do tipo porta-aviões.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class PortaAviao extends Navio {
    public PortaAviao(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public PortaAviao() {
        super();
    }

    public PortaAviao(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
