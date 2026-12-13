package com.cesur.gestionalumnos.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

import com.cesur.gestionalumnos.model.Alumno;

/**
 * Repositorio encargado de la persistencia de alumnos en archivos txt.
 */
public class AlumnoRepository {

    private Path ruta = Path.of("datos","alumnos.txt");

    public AlumnoRepository (Path ruta) {
        this.ruta = ruta;
    }

    /**
     * Convierte el alumno al formato Nombre;Edad;Ciclo y añade el registro
     * al archivo mediante StandardOpenOption.APPEND.
     */
    public void guardar(Alumno alumno) throws IOException{
        String linea = "";
        linea += alumno.getNombre();
        linea += ";";
        linea += alumno.getEdad();
        linea += ";";
        linea += alumno.getCiclo();

        try {
            Files.createDirectories(ruta.getParent());

            try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
                writer.write(linea);
                writer.newLine();
                
            } catch (IOException e2) {
            System.out.println("[ERROR]: " + e2.getMessage());
            }

        } catch (IOException e) {
            System.out.println("[ERROR]: " + e.getMessage());
        }
    }
    /**
     * Recupera todos los registros del archivo TXT y los transforma en
     * objetos Alumno almacenados en un ArrayList.
     */
    public ArrayList<Alumno> obtenerTodos() throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        if (Files.exists(ruta) == true){
            try (BufferedReader reader = Files.newBufferedReader(ruta)){
                String lineaL;
                while((lineaL = reader.readLine()) != null) {
                    String[] campos = lineaL.split(";");
                    String nombre = campos[0];
                    int edad = Integer.parseInt(campos[1]);
                    String ciclo = campos[2];
                    Alumno alumno = new Alumno(nombre, edad, ciclo);

                    alumnos.add(alumno);
                }
                return alumnos;
            }
        } 
        // Si el archivo todavía no existe, se devuelve una lista vacía.
        return new ArrayList<>();
    }

    /**
     * Busca coincidencias parciales en los nombres sin distinguir
     * mayúsculas de minúsculas.
     */
    public ArrayList<Alumno> buscarPorNombre(String nombre)
        throws IOException {
            ArrayList<Alumno> alumnoB= new ArrayList<>();
            ArrayList<Alumno> alumnos = obtenerTodos();
            for(Alumno alumno:alumnos) {
                if(alumno.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    alumnoB.add(alumno);
                }
            }
            return alumnoB;
        
    }

    /**
     * Elimina el primer alumno con nombre igual al buscado,
     */
    public boolean eliminarPorNombre(String nombre)
        throws IOException {
            
            ArrayList<Alumno> alumnos = obtenerTodos();
            boolean encontrado = false;

            for(int i = 0; i < alumnos.size(); i++) {
                Alumno alumno = alumnos.get(i);
                if(alumno.getNombre().equalsIgnoreCase(nombre)) {
                    alumnos.remove(i);
                    encontrado = true;
                    break;
                }
            }


            if(encontrado) {

                // Sustituye el contenido por la lista actualizada.

                try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)){
                    for(Alumno alumnoNuevo:alumnos) {
                        String linea = "";
                        linea += alumnoNuevo.getNombre();
                        linea += ";";
                        linea += alumnoNuevo.getEdad();
                        linea += ";";
                        linea += alumnoNuevo.getCiclo();
                        writer.write(linea);
                        writer.newLine();
                    }
                } catch (IOException e2) {
                    System.out.println("[ERROR]: " + e2.getMessage());
                }
            }
            return encontrado; 
        }
    /**
     * Añade varios alumnos al txt reutilizando guardar().
     */
    public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException {
        for (Alumno alumno: alumnos) {
            guardar(alumno);
        }
    }

    /**
     * Sustituye completamente el archivo TXT por el array recibido.
     */
    public void sobrescribirTodos(ArrayList<Alumno> alumnos)
        throws IOException {

        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Alumno alumno : alumnos) {
                writer.write(alumno.getNombre());
                writer.write(";");
                writer.write(String.valueOf(alumno.getEdad()));
                writer.write(";");
                writer.write(alumno.getCiclo());
                writer.newLine();
            }
        }
    }
}

