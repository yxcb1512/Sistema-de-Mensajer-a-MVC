
package Modelo;

import java.io.Serializable;

public class EnvioModel implements Serializable {

    private PaqueteModel paquete;
    private String idEnvio;

    public EnvioModel() {
    }

    public EnvioModel(PaqueteModel paquete, String idEnvio) {
        this.paquete = paquete;
        this.idEnvio = idEnvio;
    }

    public EnvioModel(EnvioModel em) {
        this.paquete = em.paquete;
        this.idEnvio = em.idEnvio;
    }

    public PaqueteModel getPaquete() {
        return paquete;
    }

    public void setPaquete(PaqueteModel paquete) {
        this.paquete = paquete;
    }

    public String getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(String idEnvio) {
        this.idEnvio = idEnvio;
    }

    public double costoPorKilo() {
        if(paquete==null){
            throw new IllegalStateException("No hay ningun paquete asignado.");
        }
        return 7800 * paquete.getPeso();
    }

    public double seguroPaqueteFragil() {
        if (!paquete.isFragil()) {
            return 0;
        } else {
            return costoPorKilo() * 0.12;
        }
    }

    public double recargoPaquetePesado() {
        if(paquete.getPeso()>10){
                return costoPorKilo() * 0.15;
        }
        else{
            return 0;
        }
    }

    public double incrementoPorPaqueteUrgente() {
        if(!paquete.isUrgente()){
            return 0;
        }else{
         return costoPorKilo() * 0.10;   
        }
    }
    
    public double validarCupones(String cupon){
        switch (cupon) {
            case "FEST25":
                return -(costoTotal() * 0.25);
            case "CLIENTE12":
                return -(costoTotal() * 0.12);
            case "ANIVERSARIO30":
                return -(costoTotal() * 0.30);
            default:
                return 0;
        }
    }
    
    public double costoTotal(){
        double total= costoPorKilo()+seguroPaqueteFragil()+recargoPaquetePesado()+incrementoPorPaqueteUrgente();
        return total;
    }
}
