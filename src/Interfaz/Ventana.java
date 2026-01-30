package Interfaz;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Ventana extends JFrame {

    public static final int ancho = 800;
    public static final int alto = 800;

    Ventana(){
        //this.setSize(600,600);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        Lienzo lienzo = new Lienzo();
        this.add(lienzo);

        this.pack();
        this.setResizable(false);

        this.setLocationRelativeTo(null);
        this.setVisible(true);


        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar() == 'w'){
                    lienzo.mueveAdelante();
                }
                if(e.getKeyChar() == 's'){
                    lienzo.mueveAtras();
                }

                if(e.getKeyChar() == 'a'){
                    lienzo.mueveIzquierda();
                }
                if(e.getKeyChar() == 'd'){
                    lienzo.mueveDerecha();
                }

                if(e.getKeyChar() == ' '){
                    lienzo.mueveAbajo();
                }
                if(e.getKeyChar() == 'z'){
                    lienzo.mueveArriba();
                }

                if(e.getKeyChar() == 'q'){
                    lienzo.rotaIzquierda();
                }
                if(e.getKeyChar() == 'e'){
                    lienzo.rotaDerecha();
                }
                if(e.getKeyCode() == KeyEvent.VK_ESCAPE){
                    lienzo.reinicia();
                }

                lienzo.paintComponent(getGraphics());
            }

        });

        new Thread(){
            @Override
            public void run() {
                while(true){
                    lienzo.repaint();
                    try {
                        sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }.start();
    }

    public static void main(String[] args) {
        new Ventana();
    }
}
