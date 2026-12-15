package org.example.ui;

import org.example.Jogador;
import org.example.Main;
import org.example.Partida;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/****************************
 * Classe: TelaBatalha
 * Descrição: Exibe a interface Swing e recebe as jogadas da Batalha Naval.
 * Autor(es): Mateus Martins, Victor Martins, Isly do Nascimento
 ****************************/
public class TelaBatalha extends JFrame {
    private JPanel pnlPrincipal;
    private JPanel pnlTabuleiros;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblStatus;
    private JButton btnNovoJogo;

    private final int maxJogadas;
    private final Random random = new Random();
    private Partida partida;
    private JButton[][] botoesJogador;
    private JButton[][] botoesComputador;

    public TelaBatalha(int maxJogadas) {
        this.maxJogadas = maxJogadas;
        setContentPane(pnlPrincipal);
        setTitle("Batalha Naval");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(850, 560));
        setLocationRelativeTo(null);

        btnNovoJogo.addActionListener(evento -> iniciarNovaPartida());
        iniciarNovaPartida();
    }

    private void iniciarNovaPartida() {
        Main.inicializaJogo();
        partida = new Partida(Main.jogador1, Main.jogador2, maxJogadas);
        pnlTabuleiros.removeAll();
        pnlTabuleiros.setLayout(new GridLayout(1, 2, 20, 0));
        botoesJogador = criarTabuleiro("Seu tabuleiro", Main.jogador1, false);
        botoesComputador = criarTabuleiro("Tabuleiro do computador — clique para atacar",
                Main.jogador2, true);
        atualizarTabuleiros();
    }

    private JButton[][] criarTabuleiro(String titulo, Jogador jogador, boolean permiteAtaque) {
        JPanel pnlTabuleiro = new JPanel(new BorderLayout(0, 8));
        pnlTabuleiro.setBorder(BorderFactory.createTitledBorder(titulo));
        JPanel pnlCelulas = new JPanel(new GridLayout(Main.NLINHAS_TABULEIRO + 1,
                Main.NCOLUNAS_TABULEIRO + 1, 2, 2));
        pnlCelulas.add(new javax.swing.JLabel(""));
        for (int coluna = 1; coluna <= Main.NCOLUNAS_TABULEIRO; coluna++) {
            javax.swing.JLabel lblColuna = new javax.swing.JLabel(
                    Integer.toString(coluna), SwingConstants.CENTER);
            pnlCelulas.add(lblColuna);
        }

        JButton[][] botoes = new JButton[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];
        for (int linha = 0; linha < Main.NLINHAS_TABULEIRO; linha++) {
            javax.swing.JLabel lblLinha = new javax.swing.JLabel(
                    Character.toString((char) ('A' + linha)), SwingConstants.CENTER);
            pnlCelulas.add(lblLinha);
            for (int coluna = 0; coluna < Main.NCOLUNAS_TABULEIRO; coluna++) {
                JButton btnCelula = new JButton();
                btnCelula.setName("btnCelula" + (char) ('A' + linha) + (coluna + 1));
                btnCelula.setFont(btnCelula.getFont().deriveFont(Font.BOLD, 14f));
                btnCelula.setFocusPainted(false);
                botoes[linha][coluna] = btnCelula;
                if (permiteAtaque) {
                    final int linhaAtaque = linha;
                    final int colunaAtaque = coluna;
                    btnCelula.addActionListener(evento ->
                            realizarJogada(linhaAtaque, colunaAtaque));
                } else {
                    btnCelula.setEnabled(false);
                }
                pnlCelulas.add(btnCelula);
            }
        }
        pnlTabuleiro.add(pnlCelulas, BorderLayout.CENTER);
        pnlTabuleiros.add(pnlTabuleiro);
        return botoes;
    }

    private void realizarJogada(int linha, int coluna) {
        boolean acertou = partida.atacar(Main.jogador1, linha, coluna);
        StringBuilder resultado = new StringBuilder(
                acertou ? "Você acertou um navio!" : "Seu tiro caiu na água.");

        while (!partida.isFinalizada() && partida.getJogadorDaVez() == Main.jogador2) {
            int[] jogadaComputador = escolherJogadaComputador();
            boolean computadorAcertou = partida.atacar(Main.jogador2,
                    jogadaComputador[0], jogadaComputador[1]);
            resultado.append(computadorAcertou
                    ? " Computador acertou e joga de novo."
                    : " Computador errou.");
        }

        atualizarTabuleiros();
        if (partida.isFinalizada()) {
            apresentarResultado();
        } else {
            atualizarStatus(resultado + " " + textoJogadorDaVez());
        }
    }

    private int[] escolherJogadaComputador() {
        List<int[]> disponiveis = new ArrayList<>();
        for (int linha = 0; linha < Main.NLINHAS_TABULEIRO; linha++) {
            for (int coluna = 0; coluna < Main.NCOLUNAS_TABULEIRO; coluna++) {
                if (!Main.jogador1.foiAtacado(linha, coluna)) {
                    disponiveis.add(new int[]{linha, coluna});
                }
            }
        }
        return disponiveis.get(random.nextInt(disponiveis.size()));
    }

    private void atualizarTabuleiros() {
        for (int linha = 0; linha < Main.NLINHAS_TABULEIRO; linha++) {
            for (int coluna = 0; coluna < Main.NCOLUNAS_TABULEIRO; coluna++) {
                atualizarCelula(botoesJogador[linha][coluna], Main.jogador1, linha, coluna);
                atualizarCelula(botoesComputador[linha][coluna], Main.jogador2, linha, coluna);
            }
        }
        boolean jogoAtivo = !partida.isFinalizada()
                && partida.getJogadorDaVez() == Main.jogador1;
        for (int linha = 0; linha < Main.NLINHAS_TABULEIRO; linha++) {
            for (int coluna = 0; coluna < Main.NCOLUNAS_TABULEIRO; coluna++) {
                botoesComputador[linha][coluna].setEnabled(jogoAtivo
                        && !Main.jogador2.foiAtacado(linha, coluna));
            }
        }
        String placar = "Você: " + Main.jogador1.getScore() + " acertos — "
                + Main.jogador1.getJogadasFeitas() + "/" + maxJogadas
                + " jogadas | Computador: " + Main.jogador2.getScore()
                + " acertos — " + Main.jogador2.getJogadasFeitas() + "/" + maxJogadas;
        atualizarStatus(placar + " | " + textoJogadorDaVez());
    }

    private String textoJogadorDaVez() {
        return partida.getJogadorDaVez() == Main.jogador1
                ? "Sua vez." : "Vez do computador.";
    }

    private void atualizarCelula(JButton btnCelula, Jogador jogador, int linha, int coluna) {
        btnCelula.setForeground(Color.BLACK);
        if (jogador.foiAtacado(linha, coluna)) {
            if (jogador.foiAtingido(linha, coluna)) {
                btnCelula.setText("X");
                btnCelula.setForeground(new Color(180, 35, 35));
            } else {
                btnCelula.setText("●");
                btnCelula.setForeground(new Color(40, 100, 160));
            }
        } else {
            btnCelula.setText("");
        }
    }

    private void atualizarStatus(String mensagem) {
        lblStatus.setText(mensagem);
    }

    private void apresentarResultado() {
        Jogador vencedor = partida.getVencedor();
        String resultado = vencedor == null ? "Empate!"
                : "Vencedor: " + vencedor.getNickname() + "!";
        JOptionPane.showMessageDialog(this, resultado + "\nPlacar: "
                + Main.jogador1.getScore() + " x " + Main.jogador2.getScore(),
                "Fim de jogo", JOptionPane.INFORMATION_MESSAGE);
        atualizarStatus(resultado + " Placar: "
                + Main.jogador1.getScore() + " x " + Main.jogador2.getScore());

        int resposta = JOptionPane.showConfirmDialog(this,
                "Quer jogar novamente?", "Jogar novamente?",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (resposta == JOptionPane.YES_OPTION) {
            iniciarNovaPartida();
        } else {
            dispose();
        }
    }
}
