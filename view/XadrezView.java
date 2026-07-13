/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author eduar
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.HashMap;
import javax.swing.border.Border;

import javax.swing.UIManager;
import javax.swing.JOptionPane;



public class XadrezView extends JFrame {
    private final int TAM = 8;
    private final JLabel[][] casas = new JLabel[TAM][TAM];
    private JLabel mensagemTurno;
    private final HashMap<String, ImageIcon> imagens = new HashMap<>();
    private final JPanel painelTabuleiro;
    private final Border bordaNormalClaro = BorderFactory.createLineBorder(new Color(240, 217, 181), 0);
    private final Border bordaNormalEscuro = BorderFactory.createLineBorder(new Color(181, 136, 99), 0);
    private final Border bordaDestaque = BorderFactory.createLineBorder(Color.YELLOW, 3);


    public XadrezView() {
        setTitle("Xadrez");
        setSize(800, 850); // altura maior para caber mensagem embaixo
        setLocationRelativeTo(null); //centraliza a tela
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        painelTabuleiro = new JPanel(new GridLayout(TAM, TAM));
        add(painelTabuleiro, BorderLayout.CENTER);

        carregarImagens();
        configurarPainelInferior();
        inicializaTabuleiro();

        setVisible(true);
    }

     private void inicializaTabuleiro() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                JLabel casa = new JLabel();
                casa.setOpaque(true);
                casa.setHorizontalAlignment(JLabel.CENTER);
                if ((i + j) % 2 == 0) {
                    casa.setBackground(new Color(240, 217, 181));
                    casa.setBorder(bordaNormalClaro);
                } else {
                    casa.setBackground(new Color(181, 136, 99));
                    casa.setBorder(bordaNormalEscuro);
                }
                casas[i][j] = casa;
                painelTabuleiro.add(casa);
            }
        }
    }

    public void destacarCasa(int linha, int coluna) {
     // Remove destaque anterior antes, para garantir só 1 destaque
     limparDestaque();

     if (linha >= 0 && linha < TAM && coluna >= 0 && coluna < TAM) {
         casas[linha][coluna].setBorder(bordaDestaque);
     }
    }

    public void limparDestaque() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if ((i + j) % 2 == 0) {
                    casas[i][j].setBorder(bordaNormalClaro);
                } else {
                    casas[i][j].setBorder(bordaNormalEscuro);
                }
            }
        }
    }
    
    private BufferedImage redimensionarImagemComQualidade(Image imagemOriginal, int largura, int altura) {
        BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagemRedimensionada.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.drawImage(imagemOriginal, 0, 0, largura, altura, null);
        g2d.dispose();

        return imagemRedimensionada;
    }
    
    private void carregarImagens() {
        String[] simbolos = {"BP", "BB", "TP", "TB", "CP", "CB", "DP", "DB", "RP", "RB", "PP", "PB"};
        for (String sim : simbolos) {
            URL url = getClass().getResource("/view/images/" + sim + ".png");
            if (url != null) {
                ImageIcon original = new ImageIcon(url);
                Image imagemOriginal = original.getImage();

                // Redimensiona com qualidade
                BufferedImage imagemRedimensionada = redimensionarImagemComQualidade(imagemOriginal, 100, 100);
                ImageIcon redimensionada = new ImageIcon(imagemRedimensionada);

                imagens.put(sim, redimensionada);
            } else {
                System.out.println("Imagem não encontrada: " + sim);
            }
        }
    }

    public void setImagemPorSimbolo(int linha, int coluna, String simbolo) {
        ImageIcon img = imagens.get(simbolo);
        casas[linha][coluna].setIcon(img);
    }

    public void removerImagem(int linha, int coluna) {
        casas[linha][coluna].setIcon(null);
    }

    public void adicionarListener(int linha, int coluna, ActionListener listener) {
        casas[linha][coluna].addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listener.actionPerformed(null);
            }
        });
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
    
    
    public void erroMensagem(String msg) {
        JOptionPane.showMessageDialog(this,msg,"Erro",JOptionPane.ERROR_MESSAGE);
    }

    private void configurarPainelInferior() {
        mensagemTurno = new JLabel(" ");
        mensagemTurno.setFont(new Font("Arial", Font.BOLD, 16));
        mensagemTurno.setHorizontalAlignment(SwingConstants.CENTER);
        add(mensagemTurno, BorderLayout.SOUTH);
    }

    public void setMensagemTurno(String msg) {
        mensagemTurno.setText(msg);
    }
    
   
    public int DesejaReiniciar() {
        UIManager.put("OptionPane.yesButtonText", "Sim");
        UIManager.put("OptionPane.noButtonText", "Não");
        return JOptionPane.showConfirmDialog(this, "Deseja jogar novamente?", "Reiniciar", JOptionPane.YES_NO_OPTION);
    }

    public void reiniciarTabuleiro() {
        painelTabuleiro.removeAll();
        inicializaTabuleiro(); // recria o tabuleiro visual (JLabels)

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                casas[i][j].setIcon(null); // remove ícones de peças anteriores
            }
        }

        repaint(); // desenha de novo o tabuleiro visualmente.
        revalidate(); //garante que o novo tabuleiro seja corretamente colocado.
        
    }

}
