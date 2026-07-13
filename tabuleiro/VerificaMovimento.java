/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public class VerificaMovimento {
    
    //Verifica se possui peças no caminho do destino
  
    public static boolean podeMoverDiagonal(int linha, int coluna, int destinoLinha, int destinoColuna, Tabuleiro tabuleiro) throws MovementNotAllowedException{
       
        int posiLinha = linha;
        int posiColuna = coluna;
        
        if ((posiLinha > destinoLinha) && (posiColuna > destinoColuna)){
            posiLinha--;
            posiColuna--;
            while ((posiLinha != destinoLinha) && (posiColuna != destinoColuna)){
                Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                if (pecaCaminho != null){
                    throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                }
                posiLinha--;
                posiColuna--;    
            }
        } else if ((posiLinha < destinoLinha) && (posiColuna < destinoColuna)){
            posiLinha++;
            posiColuna++;
            while ((posiLinha != destinoLinha) && (posiColuna != destinoColuna)){
                Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                if (pecaCaminho != null){
                    throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                }
                posiLinha++;
                posiColuna++;
            }
        } else if ((posiLinha < destinoLinha) && (posiColuna > destinoColuna)){
            posiLinha++;
            posiColuna--;
            while ((posiLinha != destinoLinha) && (posiColuna != destinoColuna)){
                Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                if (pecaCaminho != null){
                    throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                }
                posiLinha++;
                posiColuna--;
            }
        }else if ((posiLinha > destinoLinha) && (posiColuna < destinoColuna)){
            posiLinha--;
            posiColuna++;
            while ((posiLinha != destinoLinha) && (posiColuna != destinoColuna)){
                Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                if (pecaCaminho != null){
                    throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                }
                posiLinha--;
                posiColuna++;
            }
        }
        
        return true;  
    }
    
    public static boolean podeMoverVertical(int linha, int coluna, int destinoLinha, int destinoColuna, Tabuleiro tabuleiro) throws MovementNotAllowedException{
         int posiLinha = linha;
         int posiColuna = coluna;
         if (posiLinha < destinoLinha) {
                posiLinha++;
                while (posiLinha < destinoLinha) {
                    Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                    if (pecaCaminho != null) {
                        throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                    }
                    posiLinha++;
                }
            } else {
                posiLinha--;
                while (posiLinha > destinoLinha) {
                    Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                    if (pecaCaminho != null) {
                        throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                    }
                    posiLinha--;
                }
            }
        return true;
     }
    
    public static boolean podeMoverHorizontal(int linha, int coluna, int destinoLinha, int destinoColuna, Tabuleiro tabuleiro) throws MovementNotAllowedException{
        int posiLinha = linha;
        int posiColuna = coluna;
        if (posiColuna < destinoColuna) {
                    posiColuna++; 
                    while (posiColuna < destinoColuna) {
                        Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                        if (pecaCaminho != null) {
                            throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                        }
                        posiColuna++;
                    }
        } else {
            posiColuna--;
            while (posiColuna > destinoColuna) {
                Peca pecaCaminho = tabuleiro.getPeca(posiLinha, posiColuna);
                if (pecaCaminho != null) {
                    throw new MovementNotAllowedException("Não é possível chegar ao destino pois existem peças no caminho.");
                }
                posiColuna--;
            }
        }
        return true;
        }
}
