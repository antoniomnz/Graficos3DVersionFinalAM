package Interfaz;

import Geometrías.Camara;
import Geometrías.Cuerpos.Cubo;
import Geometrías.Cuerpos.Tetraedro;
import Geometrías.Cuerpos.Tetraedro2;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;
import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Escena {

    private final ArrayList<Geometria> listaGeometrias = new ArrayList<>();
    private final Camara camara;

    Escena(){
        this.camara = new Camara(0,0,0);

        Punto centroide1 = new Punto(0,0,10);
        Punto centroide2 = new Punto(0,0,10);

        Tetraedro tetraedro = new Tetraedro(new Punto(0,0,5),1.0);
        //Tetraedro2 tetraedro2 = new Tetraedro2(new Punto(0,-1,2),0.5);
        Cubo cubo1 = new Cubo(centroide1, 1.0);
        //Cubo cubo2 = new Cubo(centroide2,0.5);

        cubo1.adjuntate(tetraedro);

        listaGeometrias.add(centroide1);
        listaGeometrias.add(centroide2);
        listaGeometrias.add(cubo1);
        //listaGeometrias.add(cubo2);
        //listaGeometrias.add(tetraedro);
        //listaGeometrias.add(tetraedro2);

        Thread t = new Thread(){
            @Override
            public void run() {
                while(true){
                    double[] angs1 = new double[]{0, Math.toRadians(10), 0};
                    double[] angs2 = new double[]{0, -Math.toRadians(10), 0};
                    cubo1.gira(angs1,centroide1);
                    //cubo2.gira(angs1,centroide2);

                    try {
                        sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };

        t.start();
    }

    public void pintate(Graphics2D g2d){
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).proyectate(camara);
        }
        for(int i = 0; i < listaGeometrias.size(); i++){
         listaGeometrias.get(i).pintate(g2d);
        }
    }

    public void mueveteAdelante(){
        this.camara.mueveAdelante();
    }

    public void mueveteAtras(){
        this.camara.mueveAtras();
    }

    public void mueveteArriba(){
        this.camara.mueveArriba();
    }

    public void mueveteAbajo(){
        this.camara.mueveAbajo();
    }

    public void mueveteIzquierda(){
        this.camara.mueveIzquierda();
    }

    public void mueveteDerecha(){
        this.camara.mueveDerecha();
    }

    public void rotaIzquierda() {
        this.camara.rotaIzquierda();
    }

    public void rotaDerecha() {
        this.camara.rotaDerecha();
    }

    public void reinicia(){
        this.camara.reinicia();
    }

    public SerialPort inicializaPuertoSerial(){
        SerialPort[] puertos  = SerialPort.getCommPorts();

        for(int i = 0; i < puertos.length; i++){
            System.out.println(i+")" + puertos[i].getSystemPortName());
        }

        Scanner s = new Scanner((System.in));
        int indice = s.nextInt();

        System.out.println("Se eligió el puerto " + indice);

        puertos[indice].setBaudRate(115200);
        puertos[indice].openPort();
        puertos[indice].addDataListener(new SerialPortDataListener() {
            @Override
            public int getListeningEvents() {
                return SerialPort.LISTENING_EVENT_DATA_RECEIVED;
            }

            @Override
            public void serialEvent(SerialPortEvent serialPortEvent) {
                String texto = new String(serialPortEvent.getReceivedData());

                int milis = Integer.parseInt(texto);

                double grados = 20.0;

                Punto c1 = (Punto) listaGeometrias.get(0);
                Punto c2 = (Punto) listaGeometrias.get(1);
                Cubo cubo1 = (Cubo) listaGeometrias.get(2);
                Cubo cubo2 = (Cubo) listaGeometrias.get(3);

                double[] angulos1 = new double[]{0, -grados, 0};
                double[] angulos2 = new double[]{0, -grados, 0};

                System.out.println(Arrays.toString(angulos1));
                System.out.println(Arrays.toString(angulos2));

                cubo1.gira(angulos1, c1);
                cubo2.gira(angulos2, c2);
            }
        });

        return puertos[indice];
    }
}

