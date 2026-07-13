/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author eduar
 */
import tabuleiro.Tabuleiro;
import view.XadrezView;
import controller.XadrezController;

public class Main {
  
    public static void main(String[] args) {
        Tabuleiro tabuleiro = new Tabuleiro(); // Inicializa o modelo (lógica do jogo)
        XadrezView view = new XadrezView(); // Inicializa a interface gráfica 
        XadrezController controller = new XadrezController(tabuleiro, view); // Inicializa o controlador (conecta a lógica com a interface)
    }
}


