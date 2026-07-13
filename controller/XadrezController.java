/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author eduar
 */



import javax.swing.JOptionPane;
import tabuleiro.*;
import view.XadrezView;

public class XadrezController {

    private final Tabuleiro tabuleiro;
    private final XadrezView view;

    private int origemLinha = -1;
    private int origemColuna = -1;
    private boolean turnoBranco = true;
    private boolean jogoAtivo = true;
    private final int TAM = 8;

    public XadrezController(Tabuleiro tabuleiro, XadrezView view) {
        this.tabuleiro = tabuleiro;
        this.view = view;

        atualizarView(); // mostra peças
        configurarListeners(); // adiciona eventos de clique
        view.setMensagemTurno("JOGADOR BRANCO");
    }

    private void configurarListeners() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                final int linha = i;
                final int coluna = j;

                view.adicionarListener(linha, coluna, e -> {
                    tratarClique(linha, coluna);
                });
            }
        }
    }
    
    private void verificarFimDeJogo() {
        if (!tabuleiro.doisReis()) {
            jogoAtivo = false;
            if (tabuleiro.isReiBrancoVivo()) {
                view.mostrarMensagem("O JOGADOR DE BRANCAS VENCEU");
            } else {
                view.mostrarMensagem("O JOGADOR DE PRETAS VENCEU");
            }

            int opcao = view.DesejaReiniciar();
            if (opcao == JOptionPane.YES_OPTION) {
                reiniciarJogo();
            } else {
                System.exit(0);
            }
        }
    }

    private void tratarClique(int linha, int coluna) {
        try {
            if (!jogoAtivo) return;
            if (origemLinha == -1 && origemColuna == -1) {
                Peca peca = tabuleiro.getPeca(linha, coluna);

                if (peca == null) {
                    view.erroMensagem("Movimento inválido: não há peça na posição de origem.");
                    return;
                }

                String corEsperada;
                if (turnoBranco == true) {
                    corEsperada = "branco";
                } else {
                    corEsperada = "preto";
                }

                if (peca.getCor().equals(corEsperada) == false) {
                    view.erroMensagem("Movimento inválido: não se pode mover as peças de seu oponente.");
                    return;
                }

                origemLinha = linha;
                origemColuna = coluna;
                view.destacarCasa(linha, coluna);

            } else {
                Peca peca = tabuleiro.getPeca(origemLinha, origemColuna);
                peca.mover(linha, coluna, tabuleiro);
                view.limparDestaque();
                
                origemLinha = -1;
                origemColuna = -1;

                atualizarView();
                verificarFimDeJogo();

                if (turnoBranco == true) {
                    turnoBranco = false;
                    view.setMensagemTurno("JOGADOR PRETO");
                } else {
                    turnoBranco = true;
                    view.setMensagemTurno("JOGADOR BRANCO");
                }
            }
        } catch (MovementNotAllowedException e) {
            view.erroMensagem(e.getMessage());
            origemLinha = -1;
            origemColuna = -1;
            view.limparDestaque();

        } catch (Exception e) {
            view.erroMensagem(e.getMessage());
            origemLinha = -1;
            origemColuna = -1;
            view.limparDestaque();

        }
    }
    
    private void atualizarView() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                Peca peca = tabuleiro.getPeca(i, j);
                if (peca != null) {
                    view.setImagemPorSimbolo(i, j, peca.getSimbolo());
                } else {
                    view.removerImagem(i, j);
                }
            }
        }
    }
    
    public void reiniciarJogo() {
        tabuleiro.inicializaTabuleiro();        
        origemLinha = -1;
        origemColuna = -1;
        turnoBranco = true;
        jogoAtivo = true; 
        view.reiniciarTabuleiro(); // limpa interface
        configurarListeners();    // adiciona listeners nos novos JLabels
        view.setMensagemTurno("JOGADOR BRANCO");

        atualizarView(); // mostra as peças corretamente
        
    }

}
