/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ArchivoBinarioAlmacenamiento;
import Modelo.EnvioModel;
import java.util.ArrayList;

public class EnvioController {

    private ArchivoBinarioAlmacenamiento<EnvioModel> archivo;

    public EnvioController() {
        this.archivo = new ArchivoBinarioAlmacenamiento<>("envios.dat");
    }
    
    public String registrarEnvio(EnvioModel nuevoEnvio) {
        try {
            ArrayList<EnvioModel> lista = archivo.cargar();

            for (EnvioModel e : lista) {
                if (e.getIdEnvio().equalsIgnoreCase(nuevoEnvio.getIdEnvio())) {
                    return "Ya existe un envío con ese ID..";
                }
            }
            lista.add(nuevoEnvio);
            archivo.guardar(lista);
            return "Envío registrado correctamente";

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public EnvioModel buscarEnvio(String idEnvio) {
        ArrayList<EnvioModel> lista = archivo.cargar();

        for (EnvioModel e : lista) {
            if (e.getIdEnvio().equalsIgnoreCase(idEnvio)) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<EnvioModel> listarEnvios() {
        return archivo.cargar();
    }

    public String eliminarEnvio(String idEnvio) {
        ArrayList<EnvioModel> lista = archivo.cargar();

        for (EnvioModel e : lista) {
            if (e.getIdEnvio().equalsIgnoreCase(idEnvio)) {
                lista.remove(e);
                archivo.guardar(lista);
                return "El envio ha sido cancelado...";
            }
        }
        return "No se encontró el envío";
    }

}
