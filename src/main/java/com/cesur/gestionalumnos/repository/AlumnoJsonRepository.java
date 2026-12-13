package com.cesur.gestionalumnos.repository;

import com.cesur.gestionalumnos.model.Alumno;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Repositorio responsable de la lectura y escritura de archivos JSON utiliza Jackson.
 */
public class AlumnoJsonRepository {

    private ObjectMapper mapper;

    /**
     * Constructor que inicializa el ObjectMapper de Jackson.
     */
    public AlumnoJsonRepository() {
        this.mapper = new ObjectMapper();
    }

    /**
     * Deserializa un archivo JSON en una lista de objetos Alumno mediante readValue() y TypeReference.
     */
    public ArrayList<Alumno> leer(Path ruta)
            throws IOException {
        ArrayList<Alumno> listaAlumnos = this.mapper.readValue(
            ruta.toFile(), 
            new TypeReference<ArrayList<Alumno>>() {}
        );
        return listaAlumnos;
    }

    /**
     * Serializa la lista de alumnos en formato JSON legible y reemplaza el contenido del archivo indicado.
     */
    public void escribir(Path ruta, ArrayList<Alumno> alumnos)
            throws IOException {
        ObjectWriter writer = this.mapper.writerWithDefaultPrettyPrinter();
        writer.writeValue(ruta.toFile(), alumnos);
    }    

    public ObjectMapper getMapper() {
        return mapper;
    }
}
