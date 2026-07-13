/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
import java.util.Scanner;

public class Jogo {
    
    public static void main(String[] args) throws MovementNotAllowedException{
        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.imprimirTabuleiro();
        Scanner input = new Scanner(System.in);
        
        boolean turnoBranco = true;

        while (tabuleiro.doisReis()) {
            System.out.println();
            if (turnoBranco) {
                System.out.println("JOGADOR BRANCO");
            } else {
                System.out.println("JOGADOR PRETO");
            }

            try {
                System.out.print("Digite a posição de origem: ");
                String posiOrigem = input.nextLine();
                int coluna = tabuleiro.getColuna(posiOrigem);
                int linha = tabuleiro.getLinha(posiOrigem);
                Peca peca = tabuleiro.getPeca(linha, coluna);

                if (peca == null) {
                    throw new MovementNotAllowedException("Movimento inválido: não há peça na posição de origem.");
                }
                
                String corEsperada;
                if (turnoBranco) {
                    corEsperada = "branco";
                } else {
                    corEsperada = "preto";
                }

                if (!peca.getCor().equals(corEsperada)) {
                    throw new MovementNotAllowedException("Movimento inválido: não se pode mover as peças de seu oponente.");
                }

                System.out.print("Digite a posição de destino: ");
                String posiDestino = input.nextLine();
                int destinoColuna = tabuleiro.getColuna(posiDestino);
                int destinoLinha = tabuleiro.getLinha(posiDestino);

                peca.mover(destinoLinha, destinoColuna, tabuleiro);
                tabuleiro.imprimirTabuleiro();

                // Troca de turno
                turnoBranco = !turnoBranco;

            } catch (MovementNotAllowedException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        System.out.println("Fim de jogo. Um dos reis foi capturado.");
       
        if (tabuleiro.isReiBrancoVivo()&& !tabuleiro.isReiPretoVivo()){
            System.out.println("O JOGADOR DE BRANCAS VENCEU");
        }else{
            System.out.println("O JOGADOR DE PRETAS VENCEU");
        }
    }
}
