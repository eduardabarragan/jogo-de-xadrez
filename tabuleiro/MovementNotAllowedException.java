package tabuleiro;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eduar
 */
public class MovementNotAllowedException extends Exception {
        public MovementNotAllowedException(String mensagem) {
            super(mensagem);
        }
}
