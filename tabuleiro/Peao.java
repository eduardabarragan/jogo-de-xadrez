/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public class Peao extends Peca {
    
    public Peao(int linha, int coluna, String cor){
        super(linha, coluna, cor);
    }

  
    @Override
    public void mover(int destinoLinha, int destinoColuna, Tabuleiro tabuleiro) throws MovementNotAllowedException {
        int passosLinha = Math.abs(destinoLinha - this.linha);
        int passosColuna = Math.abs(destinoColuna - this.coluna);
        
        // Verifica se destino está dentro do tabuleiro
        if (destinoLinha < 0 || destinoLinha > 7 || destinoColuna < 0 || destinoColuna > 7) {
            throw new MovementNotAllowedException("Destino fora dos limites do tabuleiro.");
        }
        
        //Verficica se realizou algum movimento
        if (destinoLinha == this.linha && destinoColuna == this.coluna){
            throw new MovementNotAllowedException("Não realizou nenhum movimento, continua no mesmo local"); 
        }
        
        //Verifica se movimento é vertical ou captura diagonal
        if (!((passosColuna == 0 && (passosLinha == 1 || passosLinha == 2)) || (passosColuna == 1 && passosLinha == 1))) {
            throw new MovementNotAllowedException("Movimento inválido para o Peão.");
        }

        //Vefifica se é a primeira vez que movo o Peão
        if (!((this.linha == 6 && this.cor.equals("branco")) || (this.linha == 1 && this.cor.equals("preto"))) && passosLinha == 2) {
            throw new MovementNotAllowedException("Movimento inválido para o Peão: só pode andar dois passos em sua primeira jogada.");
        }

        // Verifica se o Peão anda até duas casas (caso seja sua primeira jogada, o que significa que não ficou na condição anterior)
        if  ((this.coluna == destinoColuna) && (passosLinha > 2)) {
            throw new MovementNotAllowedException("Movimento inválido para o Peão: só pode andar no máximo dois passos na primeira jogada.");
        }

        //Verifica se o movimento não volta para trás
        if ((this.cor.equals("preto")) && (this.linha > destinoLinha)){
            throw new MovementNotAllowedException("Movimento inválido para o Peão: deve andar sempre para frente.");

        } else if ((this.cor.equals("branco")) && (this.linha < destinoLinha)){
            throw new MovementNotAllowedException("Movimento inválido para o Peão: deve andar sempre para frente.");
        }

        //Verifica se o movimento na diagonal captura uma peça de seu oponente
        Peca destino = tabuleiro.getPeca(destinoLinha, destinoColuna);
        if (passosLinha == 1 && passosColuna == 1){
            if (destino == null) {
                  throw new MovementNotAllowedException("O Peão só pode andar na diagonal para capturar uma peça de seu oponente.");
            }else if (destino.getCor().equals(this.cor)) {
                throw new MovementNotAllowedException("Não é possível capturar uma peça da mesma cor.");
            }
        }

        //Não permite que o Peão realize a captura na vertical 
        if ((passosColuna == 0) && (passosLinha == 1) && destino != null) {
            throw new MovementNotAllowedException("Não é possível avançar sobre outra peça na vertical");
        }

        // Verifica se quando é a primeira jogada e se anda duas casas, se existe outra peça no meio ou no destino
        if ((passosColuna == 0) && (passosLinha == 2)) {
            Peca meio;
            if (this.cor.equals("preto")) {
                meio = tabuleiro.getPeca(this.linha + 1, this.coluna);
                if (meio != null) {
                    throw new MovementNotAllowedException("Movimento inválido: há uma peça no meio do caminho.");
                }
                if (tabuleiro.getPeca(destinoLinha, destinoColuna) != null) {
                    throw new MovementNotAllowedException("Movimento inválido: o destino está ocupado. Peões só podem capturar na diagonal.");
                }
            } else if (this.cor.equals("branco")) {
                meio = tabuleiro.getPeca(this.linha - 1, this.coluna);
                if (meio != null) {
                    throw new MovementNotAllowedException("Movimento inválido: há uma peça no meio do caminho.");
                }
                if (tabuleiro.getPeca(destinoLinha, destinoColuna) != null) {
                    throw new MovementNotAllowedException("Movimento inválido: o destino está ocupado. Peões só podem capturar na diagonal.");
                }
            }
        }


        // Move
        if (destino != null && destino instanceof Rei) {
            if (destino.getCor().equals("branco")) {
                tabuleiro.setReiBrancoVivo(false);
            } else {
                tabuleiro.setReiPretoVivo(false);
            }
        }
        tabuleiro.removePeca(this.linha, this.coluna);
        tabuleiro.colocaPeca(this, destinoLinha, destinoColuna);
        this.linha = destinoLinha;
        this.coluna = destinoColuna;

    }

     @Override
    public String getSimbolo() {
       if (this.cor.equals("preto")){
           return "PP";
       } else{
           return "PB";
       }
    }
}
