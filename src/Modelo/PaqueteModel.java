/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.io.Serializable;

/**
 *
 * @author yeire
 */
public class PaqueteModel implements Serializable{
    private String idPaquete;
    private int peso;
    private double valor;
    private String contenido;
    private boolean fragil;
    private boolean urgente;
    

    public PaqueteModel() {
    }

    public PaqueteModel(String idPaquete,int peso, double valor, String contenido, boolean fragil, boolean urgente) {
        this.idPaquete = idPaquete;
        this.peso = peso;
        this.valor = valor;
        this.contenido = contenido;
        this.fragil = fragil;
        this.urgente = urgente;
    }

    public PaqueteModel(PaqueteModel pm) {
        this.idPaquete = pm.idPaquete;
        this.peso = pm.peso;
        this.valor = pm.valor;
        this.contenido = pm.contenido;
        this.fragil = pm.fragil;
        this.urgente = pm.urgente;
    }

    public String getIdPaquete() {
        return idPaquete;
    }

    public void setIdPaquete(String idPaquete) {
        this.idPaquete = idPaquete;
    }
    
    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        if(peso<=0){
            throw new IllegalArgumentException("El peso del paquete debe ser mayor a 0");
        }
        this.peso = peso;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if(valor<=0){
            throw new IllegalArgumentException("El valor del paquete debe ser mayor a 0");
        }
        this.valor = valor;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        if(contenido==null || contenido.trim().isEmpty()){
            throw new IllegalArgumentException("Debe indicar que contiene el paquete.");
        }
        
        this.contenido = contenido;
    }

    public boolean isFragil() {
        return fragil;
    }

    public void setFragil(boolean fragil) {
        this.fragil = fragil;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    @Override
    public String toString() {
        String salida="------Informacion del Paquete------"+"\n"
                + "Id Paquete= " + idPaquete + "\n"
                + "Peso= " + peso +"\n"
                + "Valor= " + valor +"\n"
                + "Contenido= " + contenido +"\n"
                + "Fragil= " + fragil +"\n"
                + "Urgente= " + urgente;
        
        return salida;
    }
    
    
    
}
