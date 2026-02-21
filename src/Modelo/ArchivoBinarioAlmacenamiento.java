package Modelo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ArchivoBinarioAlmacenamiento<T> {

    private final String nombreArchivo;

    public ArchivoBinarioAlmacenamiento(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void guardar(ArrayList<T> lista) {
        try (FileOutputStream archivo = new FileOutputStream(nombreArchivo); ObjectOutputStream escritura = new ObjectOutputStream(archivo)) {
            escritura.writeObject(lista);

        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public ArrayList<T> cargar() {
        ArrayList<T> lista = new ArrayList<>();
        try (FileInputStream archivo = new FileInputStream(nombreArchivo); ObjectInputStream lectura = new ObjectInputStream(archivo)) {
            lista = (ArrayList<T>) lectura.readObject();
            return lista;
        } catch (FileNotFoundException ex) {
            return lista;
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        return lista;
    }

}
