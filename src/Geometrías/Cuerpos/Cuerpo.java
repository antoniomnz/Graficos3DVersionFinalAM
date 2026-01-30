package Geometrías.Cuerpos;

import Geometrías.*;

import java.awt.*;
import java.util.ArrayList;

public abstract class Cuerpo extends Geometria {

    protected final Punto[] puntos;

    protected final Arista[] aristas;

    protected final ArrayList<Geometria> subCuerpos = new ArrayList<>();

    Cuerpo(Punto[] puntos, Arista[] aristas){
        this.puntos = puntos;
        this.aristas = aristas;
    }

    Cuerpo(int numPuntos, int numAristas){

        this.puntos = new Punto[numPuntos];
        this.aristas = new Arista[numAristas];
    }

    @Override
    public void pintate(Graphics2D g2d) {

        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].pintate(g2d);
        }

        for(int i = 0; i < this.aristas.length; i++){
            this.aristas[i].pintate(g2d);
        }

        for(int i = 0; i < this.subCuerpos.size(); i++){
            this.subCuerpos.get(i).pintate(g2d);
        }

    }

    @Override
    public void muevete(Vector vector) {
        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].muevete(vector);
        }

        for(int i = 0; i < this.subCuerpos.size(); i++){
            this.subCuerpos.get(i).muevete(vector);
        }

    }

    @Override
    public void gira(double[] angulos, Punto centroGiro) {
        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].gira(angulos, centroGiro);
        }

        for(int i = 0; i < this.subCuerpos.size(); i++){
            this.subCuerpos.get(i).gira(angulos, centroGiro);
        }

    }

    @Override
    public void proyectate(Camara camara) {
        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].proyectate(camara);
        }

        for(int i = 0; i < this.subCuerpos.size(); i++){
            this.subCuerpos.get(i).proyectate(camara);
        }
    }

    public void adjuntate(Geometria geometria){
        this.subCuerpos.add(geometria);
    }


}
