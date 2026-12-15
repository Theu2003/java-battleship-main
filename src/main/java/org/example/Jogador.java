package org.example;

/****************************
 * Classe: Jogador
 * Descrição: Representa um jogador, seu tabuleiro e seu desempenho na partida.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class Jogador {
    private String nickname;
    private int score;
    private Tabuleiro tabuleiro;
    private boolean[][] jogadasRecebidas;
    private boolean[][] acertosRecebidos;
    private int jogadasFeitas;

    public Jogador(String nickname) {
        this.nickname = nickname;
        this.score = 0;
        this.tabuleiro = new Tabuleiro(Main.NLINHAS_TABULEIRO, Main.NCOLUNAS_TABULEIRO);
        this.tabuleiro.inicializa();
        this.jogadasRecebidas = new boolean[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];
        this.acertosRecebidos = new boolean[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];
        this.jogadasFeitas = 0;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getScore() {
        return this.score;
    }

    public Tabuleiro getTabuleiro() {
        return this.tabuleiro;
    }

    public boolean foiAtacado(int linha, int coluna) {
        return this.jogadasRecebidas[linha][coluna];
    }

    public boolean foiAtingido(int linha, int coluna) {
        return this.acertosRecebidos[linha][coluna];
    }

    public int getJogadasFeitas() {
        return this.jogadasFeitas;
    }

    void registrarAtaqueRecebido(int linha, int coluna, boolean acertou) {
        this.jogadasRecebidas[linha][coluna] = true;
        this.acertosRecebidos[linha][coluna] = acertou;
    }

    void registrarJogadaFeita(boolean acertou) {
        this.jogadasFeitas++;
        if (acertou) {
            this.score++;
        }
    }
}
