/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ArchivoBinarioAlmacenamiento;
import Modelo.PaqueteModel;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class PaqueteController {

    private ArchivoBinarioAlmacenamiento<PaqueteModel> archivo;

    public PaqueteController(ArchivoBinarioAlmacenamiento<PaqueteModel> archivo) {
        this.archivo = new ArchivoBinarioAlmacenamiento<>("paquetes.dat");
    }

    public String registrarPaquete(String idPaquete, int peso, double valor, String contenido, boolean fragil, boolean urgente) {
        PaqueteModel paquete = new PaqueteModel();

        try {
            ArrayList<PaqueteModel> lista;
            paquete.setIdPaquete(idPaquete);
            paquete.setPeso(peso);
            paquete.setValor(valor);
            paquete.setContenido(contenido);
            paquete.setFragil(fragil);
            paquete.setUrgente(urgente);

            lista = archivo.cargar();

            for (PaqueteModel paque : lista) {
                if (paque.getIdPaquete().equalsIgnoreCase(idPaquete)) {
                    return "Ya existe un paquete con ese ID...";
                }
            }
            lista.add(paquete);
            archivo.guardar(lista);

            return "Paquete registado con exito...";
        } catch (Exception ex) {
            return (ex.getMessage());
        }
    }

}
