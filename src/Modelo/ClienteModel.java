
package Modelo;

import java.io.Serializable;

public class ClienteModel implements Serializable{
    private String nombre;
    private String idCliente;
    private String direccion;
    private String correo;

    public ClienteModel() {
    }

    public ClienteModel(String nombre, String idCliente, String direccion, String correo) {
        this.nombre = nombre;
        this.idCliente = idCliente;
        this.direccion = direccion;
        this.correo = correo;
    }
    
    public ClienteModel(ClienteModel cm) {
        this.nombre = cm.nombre;
        this.idCliente = cm.idCliente;
        this.direccion = cm.direccion;
        this.correo = cm.correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    
    
    
}
