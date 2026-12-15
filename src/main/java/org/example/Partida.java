package org.example;

/****************************
 * Classe: Partida
 * Descrição: Controla as regras e o andamento de uma partida entre dois jogadores.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Partida {
    private final Jogador jogador1;
    private final Jogador jogador2;
    private final int maxJogadas;
    private Jogador jogadorDaVez;

    public Partida(Jogador jogador1, Jogador jogador2, int maxJogadas) {
        if (jogador1 == null || jogador2 == null || jogador1 == jogador2) {
            throw new IllegalArgumentException("A partida precisa de dois jogadores diferentes.");
        }
        if (maxJogadas <= 0 || maxJogadas > Main.NLINHAS_TABULEIRO * Main.NCOLUNAS_TABULEIRO) {
            throw new IllegalArgumentException("O limite de jogadas deve estar entre 1 e 100.");
        }
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.maxJogadas = maxJogadas;
        this.jogadorDaVez = jogador1;
    }

    public boolean atacar(Jogador atacante, int linha, int coluna) {
        if (isFinalizada()) {
            throw new IllegalStateException("A partida já foi finalizada.");
        }
        if (atacante != jogador1 && atacante != jogador2) {
            throw new IllegalArgumentException("O jogador não participa desta partida.");
        }
        if (atacante != jogadorDaVez) {
            throw new IllegalStateException("Ainda não é a vez deste jogador.");
        }
        if (linha < 0 || linha >= Main.NLINHAS_TABULEIRO
                || coluna < 0 || coluna >= Main.NCOLUNAS_TABULEIRO) {
            throw new IllegalArgumentException("A posição está fora do tabuleiro.");
        }
        if (atacante.getJogadasFeitas() >= maxJogadas) {
            throw new IllegalStateException("O jogador já atingiu o limite de jogadas.");
        }

        Jogador alvo = atacante == jogador1 ? jogador2 : jogador1;
        if (alvo.foiAtacado(linha, coluna)) {
            throw new IllegalArgumentException("Essa posição já foi atacada.");
        }

        boolean acertou = alvo.getTabuleiro().getMatriz()[linha][coluna] != null;
        alvo.registrarAtaqueRecebido(linha, coluna, acertou);
        atacante.registrarJogadaFeita(acertou);
        atualizarJogadorDaVez(atacante, acertou);
        return acertou;
    }

    private void atualizarJogadorDaVez(Jogador atacante, boolean acertou) {
        if (isFinalizada()) {
            return;
        }

        Jogador adversario = atacante == jogador1 ? jogador2 : jogador1;
        if (acertou && atacante.getJogadasFeitas() < maxJogadas) {
            jogadorDaVez = atacante;
        } else if (adversario.getJogadasFeitas() < maxJogadas) {
            jogadorDaVez = adversario;
        } else {
            jogadorDaVez = atacante;
        }
    }

    public Jogador getJogadorDaVez() {
        return jogadorDaVez;
    }

    public boolean isFinalizada() {
        return jogador1.getJogadasFeitas() >= maxJogadas
                && jogador2.getJogadasFeitas() >= maxJogadas;
    }

    public Jogador getVencedor() {
        if (!isFinalizada() || jogador1.getScore() == jogador2.getScore()) {
            return null;
        }
        return jogador1.getScore() > jogador2.getScore() ? jogador1 : jogador2;
    }

    public int getMaxJogadas() {
        return maxJogadas;
    }

}
