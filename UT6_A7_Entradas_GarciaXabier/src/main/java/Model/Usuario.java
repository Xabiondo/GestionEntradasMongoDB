package Model;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Usuario {

    private String id;
    private String nombre;
    private double saldo ;
    private boolean esVip ;
    private ArrayList<String> misEntradas ;

    public Usuario(){

    }

    public Usuario(String nombre, double saldo, boolean esVip, ArrayList<String> misEntradas) {
        this.nombre = nombre;
        this.saldo = saldo;
        this.esVip = esVip;
        this.misEntradas = misEntradas;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isEsVip() {
        return esVip;
    }

    public void setEsVip(boolean esVip) {
        this.esVip = esVip;
    }

    public ArrayList<String> getMisEntradas() {
        return misEntradas;
    }

    public void setMisEntradas(ArrayList<String> misEntradas) {
        this.misEntradas = misEntradas;
    }
}
