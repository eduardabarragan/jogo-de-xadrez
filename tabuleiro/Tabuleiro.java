/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tabuleiro;

/**
 *
 * @author eduar
 */
public class Tabuleiro {
    private Peca[][] tabuleiro;
    private boolean reiBrancoVivo = true;
    private boolean reiPretoVivo = true;


    public Tabuleiro() {
        this.tabuleiro = new Peca[8][8];
        inicializaTabuleiro();
    }
    
    public Peca getPeca(int linha, int coluna){
        return tabuleiro[linha][coluna];
    }
    
    private void criaEColoca(Peca peca) {
    tabuleiro[peca.linha][peca.coluna] = peca;
    }

    
    public void colocaPeca(Peca peca, int linha, int coluna){
        tabuleiro[linha][coluna] = peca;
    }
    
    public void removePeca(int linha, int coluna){
        tabuleiro[linha][coluna] = null;
    }
    
    public void inicializaTabuleiro(){
         // zera o tabuleiro
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                this.tabuleiro[i][j] = null;
            }
        }

        // Peças pretas
        criaEColoca(new Torre(0,0, "preto"));
        criaEColoca(new Cavalo(0,1, "preto"));
        criaEColoca(new Bispo(0,2, "preto"));
        criaEColoca(new Dama(0,3, "preto"));
        criaEColoca(new Rei(0,4, "preto"));
        criaEColoca(new Bispo(0,5, "preto"));
        criaEColoca(new Cavalo(0,6, "preto"));
        criaEColoca(new Torre(0,7, "preto"));

        // Peças brancas
        criaEColoca(new Torre(7,0, "branco"));
        criaEColoca(new Cavalo(7,1, "branco"));
        criaEColoca(new Bispo(7,2, "branco"));
        criaEColoca(new Dama(7,3, "branco"));
        criaEColoca(new Rei(7,4, "branco"));
        criaEColoca(new Bispo(7,5, "branco"));
        criaEColoca(new Cavalo(7,6, "branco"));
        criaEColoca(new Torre(7,7, "branco"));

        // Peões pretos e brancos
        for (int i = 0; i <= 7; i++){
            criaEColoca(new Peao(1,i, "preto"));
            criaEColoca(new Peao(6,i, "branco"));
        }
    }     
    
    public void imprimirTabuleiro(){
        for (int i = 0; i <=7; i++){
            int numeroLinha = 8 - i;
            System.out.print(numeroLinha + " ");
            
            for (int j = 0; j <= 7; j++){
                Peca peca = getPeca(i, j);
                if (peca == null){
                    System.out.print("** ");
                } else{
                    System.out.print(peca.getSimbolo()+ " ");
                }
            }
            System.out.println();
        }
        System.out.print(" ");
        for (char j = 'a'; j <= 'h'; j++){
            System.out.print(" "+ j + " ");
        }
        System.out.println();
        
    }
   
    public int getColuna(String partes){
        String[] parteColuna = partes.split("");
        String coluna = parteColuna[0];
        switch (coluna) {
            case "a" -> {
                return 0;
            }
            case "b" -> {
                return 1;
            }
            case "c" -> {
                return 2;
            }
            case "d" -> {
                return 3;
            }
            case "e" -> {
                return 4;
            }
            case "f" -> {
                return 5;
            }
            case "g" -> {
                return 6;
            }
            case "h" -> {
                return 7;
            }
            default -> throw new IllegalArgumentException("Coluna inválida: " + coluna);
        } 
    }
    
     public int getLinha(String partes){
        String[] partesOrigem = partes.split("");
        int linhaInvertida = Integer.parseInt(partesOrigem[1]);
        int linha = 8 - linhaInvertida;
        return linha;
    }
     
    public boolean isReiBrancoVivo() {
    return reiBrancoVivo;
    }

    public void setReiBrancoVivo(boolean vivo) {
        this.reiBrancoVivo = vivo;
    }

    public boolean isReiPretoVivo() {
        return reiPretoVivo;
    }

    public void setReiPretoVivo(boolean vivo) {
        this.reiPretoVivo = vivo;
    }

    public boolean doisReis() {
        boolean reiBranco = false;
        boolean reiPreto = false;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Peca p = tabuleiro[i][j];
                if (p instanceof Rei) {
                    if (p.getCor().equals("branco")) {
                        reiBranco = true;
                    } else if (p.getCor().equals("preto")) {
                        reiPreto = true;
                    }
                }
            }
        }

        return reiBranco && reiPreto;
    }

  

    
}
