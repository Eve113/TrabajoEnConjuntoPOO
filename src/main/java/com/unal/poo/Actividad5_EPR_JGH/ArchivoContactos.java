package com.unal.poo.Actividad5_EPR_JGH;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.NumberFormatException;
import java.util.ArrayList;

public class ArchivoContactos {
   // En caso de que al abrir la app no exista contactos.txt, 
   //esta parte lo va a crear automaticamente
       
    private final File archivo;

    public ArchivoContactos() {

        archivo = new File("contactos.txt");

        try {

            if (!archivo.exists()) {
                archivo.createNewFile();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
    
    // Metodo agregar contacto
    public boolean agregarContacto(Contacto contacto) {

        try {

            RandomAccessFile raf =
                    new RandomAccessFile(archivo, "rw");

            String linea;

            while (raf.getFilePointer() < raf.length()) {

                linea = raf.readLine();

                String[] datos = linea.split("!");

                if (datos[0].equalsIgnoreCase(contacto.getNombre())) {

                    raf.close();
                    return false;
                }
            }

            raf.seek(raf.length());

            raf.writeBytes(contacto.toString());

            raf.writeBytes(System.lineSeparator());

            raf.close();

            return true;

        } catch (IOException e) {

            return false;
        }
    }
    
    // Metodo listar contactos
    public ArrayList<Contacto> listarContactos() {

        ArrayList<Contacto> lista = new ArrayList<>();

        try {

            RandomAccessFile raf =
                    new RandomAccessFile(archivo, "r");

            String linea;

            while (raf.getFilePointer() < raf.length()) {

                linea = raf.readLine();

                String[] datos = linea.split("!");

             if (datos.length == 2) {

                    Contacto contacto =
                            new Contacto(datos[0], datos[1]);

                    lista.add(contacto);
                }
         }

          raf.close();

        } catch (IOException e) {

           e.printStackTrace();
        }

        return lista;
    }

    // Metodo buscar contacto
    public Contacto buscarContacto(String nombreBuscado) {
        
        try {

            RandomAccessFile raf =
                    new RandomAccessFile(archivo, "r");

            String linea;

            while (raf.getFilePointer() < raf.length()) {

                linea = raf.readLine();

                String[] datos = linea.split("!");

                if (datos[0].equalsIgnoreCase(nombreBuscado)) {

                    raf.close();

                    return new Contacto(datos[0], datos[1]);
                }
            }

            raf.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return null;
    }
    
    // Metodo actualizar contacto
    public boolean actualizarContacto(String nombreBuscado, String nuevoTelefono) {

        ArrayList<Contacto> lista = listarContactos();

        boolean actualizado = false;

        try {

            RandomAccessFile raf =
                    new RandomAccessFile(archivo, "rw");

            raf.setLength(0); // Borra todo el contenido del archivo

            for (Contacto contacto : lista) {

                if (contacto.getNombre().equalsIgnoreCase(nombreBuscado)) {

                    contacto.setTelefono(nuevoTelefono);
                    actualizado = true;
                }

                raf.writeBytes(contacto.toString());
                raf.writeBytes(System.lineSeparator());
            }

            raf.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

     return actualizado;
    }
    
    // Metodo eliminar contacto
    public boolean eliminarContacto(String nombreBuscado) {

        ArrayList<Contacto> lista = listarContactos();

        boolean eliminado = false;

        try {

            RandomAccessFile raf =
                    new RandomAccessFile(archivo, "rw");

            raf.setLength(0);

            for (Contacto contacto : lista) {

                if (!contacto.getNombre().equalsIgnoreCase(nombreBuscado)) {

                    raf.writeBytes(contacto.toString());
                    raf.writeBytes(System.lineSeparator());

                } else {

                    eliminado = true;
                }
            }

            raf.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return eliminado;
    }
    
}
