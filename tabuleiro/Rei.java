/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public class Rei extends Peca{

    public Rei(int linha, int coluna, String cor) {
        super(linha, coluna, cor);
    }

    @Override
    public void mover(int destinoLinha, int destinoColuna, Tabuleiro tabuleiro) throws MovementNotAllowedException{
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
        
        // Verifica se movimento é para apenas uma casa vertical, horizontal ou diagonal
        if  ((passosLinha > 1) || (passosColuna > 1)) {
            throw new MovementNotAllowedException("Movimento inválido para o Rei: só pode andar um passo por vez.");
        }

        // Verifica se há peça da mesma cor no destino
        Peca destino = tabuleiro.getPeca(destinoLinha, destinoColuna);
        if (destino != null && destino.getCor().equals(this.cor)) {
            throw new MovementNotAllowedException("Não é possível capturar uma peça da mesma cor.");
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
           return "RP";
       } else{
           return "RB";
       }
    }

}