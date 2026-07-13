/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public  abstract class Peca {
    protected int linha;
    protected int coluna;
    protected String cor;

    public Peca(int linha, int coluna, String cor) {
        this.linha = linha;
        this.coluna = coluna;
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }
    
    public abstract void mover(int destinoLinha, int destinoColuna, Tabuleiro tabuleiro)throws MovementNotAllowedException;
    
    public abstract String getSimbolo();
    
    
}
