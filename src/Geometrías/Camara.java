package Geometrías;

import Geometrías.Cuerpos.Cubo;
import Geometrías.Cuerpos.Cuerpo;

public class Camara extends Punto {

    private Vector vVertical, vHorizontal, vProfundidad;

    public Camara(double x, double y, double z) {
        super(x, y, z);

        this.vHorizontal = new Vector(1,0,0);
        this.vVertical = new Vector(0,1,0);
        this.vProfundidad = new Vector(0,0,1);
    }

    public void rota(double[] angulos){
        gira(angulos, this);
    }

    public void rota(Vector v){
        rota(new double[]{v.x(), v.y(), v.z()});
    }

    @Override
    public void gira(double[] angulos, Punto centroGiro){
        //Cambiar espacio coordenado
        vHorizontal.rota(angulos);
        vVertical.rota(angulos);
        vProfundidad.rota(angulos);
    }

    public void proyecta(Geometria geometria){
        geometria.proyectate(this);
    }

    public double[] proyecta(Vector vector){
        double compHoriz = Vector.productoPunto(vector, this.vHorizontal);
        double compVert = Vector.productoPunto(vector, this.vVertical);
        double compProf = Vector.productoPunto(vector, this.vProfundidad);

        return new double[]{compHoriz, compVert, compProf};
    }

    public void mueveIzquierda() {
        this.muevete(this.vHorizontal.negado().escalado(0.2));
    }

    public void mueveDerecha(){
        this.muevete(this.vHorizontal.escalado(0.2));
    }

    public void mueveArriba() {
        this.muevete(this.vVertical.escalado(0.2));
    }

    public void mueveAbajo() { this.muevete(this.vVertical.negado().escalado(0.2));}

    public void rotaIzquierda() { this.rota(this.vProfundidad.escalado(0.2));}

    public void rotaDerecha() {
        this.rota(this.vProfundidad.negado().escalado(0.2));
    }

    public void mueveAtras(){
        this.muevete(this.vProfundidad.negado().escalado(0.2));
    }

    public void mueveAdelante(){
        this.muevete(this.vProfundidad.escalado(0.2));
    }

    public void reinicia() {
        this.x = 0;
        this.y = 0;
        this.z = 0;

        this.vHorizontal = new Vector(1,0,0);
        this.vVertical = new Vector(0,1,0);
        this.vProfundidad = new Vector(0,0,1);
    }
}
