/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public class Bispo extends Peca{
    
    public Bispo(int linha, int coluna, String cor) {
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
        
        // Verifica se movimento do bispo é apenas na diagonal
        if (passosLinha != passosColuna){
           throw new MovementNotAllowedException("Movimento inválido para o Bispo: ele deve andar na diagonal.");
        }
        
        // Verifica se há peça da mesma cor no destino
        Peca destino = tabuleiro.getPeca(destinoLinha, destinoColuna);
        if (destino != null && destino.getCor().equals(this.cor)) {
            throw new MovementNotAllowedException("Não é possível capturar uma peça da mesma cor.");
        }
        
        //Verifica se existem peças no caminho
        boolean verifica = VerificaMovimento.podeMoverDiagonal(this.linha, this.coluna, destinoLinha, destinoColuna, tabuleiro);
        
        if (verifica == true){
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
    
    }
    
    @Override
    public String getSimbolo() {
       if (this.cor.equals("preto")){
           return "BP";
       } else{
           return "BB";
       }
    }
    
    
}
