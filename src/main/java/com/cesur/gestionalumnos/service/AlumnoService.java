package com.cesur.gestionalumnos.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Optional;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;

/**
 * Capa de negocio de la aplicación.
 * Coordina las operaciones sobre alumnos y delega la persistencia TXT y JSON
 * a sus repositorios correspondientes.
 */
public class AlumnoService {
    private AlumnoRepository repository;
    private AlumnoJsonRepository jsonRepository;


    public AlumnoService (AlumnoRepository repository, AlumnoJsonRepository jsonRepository) {
        this.repository = repository;
        this.jsonRepository = jsonRepository;
    }

    public void registrarAlumno(String nombre, int edad, String ciclo) throws IOException {
        Alumno alumno = new Alumno (nombre, edad, ciclo);
        repository.guardar(alumno);
    }

    public ArrayList<Alumno> listarAlumnos() throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        return alumnos;
    }

    /**
     * Solicita al repositorio TXT los alumnos que contienen el nombre indicado.
     */
        public ArrayList<Alumno> buscarPorNombre(String nombre)
        throws IOException {
        return repository.buscarPorNombre(nombre);
    }

    /**
     * Solicita al repositorio TXT la eliminación de un alumno por nombre.
     */
    public boolean eliminarAlumno(String nombre)
        throws IOException {
        return repository.eliminarPorNombre(nombre);
    }

    /**
     * Recupera todos los alumnos del TXT y los entrega al repositorio JSON
     * para realizar la exportación.
     */
    public void exportarAlumnosAJson(Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        jsonRepository.escribir(ruta, alumnos);
    }

    /**
     * Lee los alumnos desde JSON y los añade a los registros existentes en TXT.
     */
    public void importarAlumnos(Path ruta)
        throws IOException {

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
        repository.guardarTodos(alumnos);
    }

    /**
     * Lee los alumnos desde JSON y reemplaza completamente el contenido del TXT.
     */
    public void importarYReemplazarAlumnos(Path ruta)
        throws IOException {

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
        repository.sobrescribirTodos(alumnos);
    }

    public AlumnoRepository getRepository() {
        return repository;
    }

    public void setRepository(AlumnoRepository repository) {
        this.repository = repository;
    }

    public AlumnoJsonRepository getJsonRepository() {
        return jsonRepository;
    }

    public void setJsonRepository(AlumnoJsonRepository jsonRepository) {
        this.jsonRepository = jsonRepository;
    }

    /**
     * Devuelve los alumnos cuyo ciclo coincide, ignorando mayúsculas y minúsculas.
     */
    public ArrayList<Alumno> buscarPorCiclo(String ciclo) throws IOException {
        ArrayList<Alumno> encontrados = new ArrayList<>();
        for (Alumno alumno : repository.obtenerTodos()) {
            if (alumno.getCiclo().equalsIgnoreCase(ciclo)) {
                encontrados.add(alumno);
            }
        }
        return encontrados;
    }

    /**
     * Modifica el primer alumno que coincide con el nombre indicado y conserva
     * los datos restantes mediante sobrescritura del archivo TXT.
     */
    public boolean modificarPorNombre(String nombre, String nuevoNombre, int edad, String ciclo)
            throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        for (Alumno alumno : alumnos) {
            if (alumno.getNombre().equalsIgnoreCase(nombre)) {
                alumno.setNombre(nuevoNombre);
                alumno.setEdad(edad);
                alumno.setCiclo(ciclo);
                repository.sobrescribirTodos(alumnos);
                return true;
            }
        }
        return false;
    }

    /**
     * Exporta únicamente los alumnos que pertenecen al ciclo indicado.
     */
    public boolean exportarAlumnosPorCiclo(String ciclo, Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = buscarPorCiclo(ciclo);
        if (alumnos.isEmpty()) {
            return false;
        }
        jsonRepository.escribir(ruta, alumnos);
        return true;
    }

    /**
     * Calcula el total, la edad media y los alumnos de edades máxima y mínima
     * utilizando una única lectura de la lista almacenada.
     */
    public Optional<Estadisticas> obtenerEstadisticas() throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        if (alumnos.isEmpty()) {
            return Optional.empty();
        }

        Alumno mayor = alumnos.get(0);
        Alumno menor = alumnos.get(0);
        long sumaEdades = 0;
        for (Alumno alumno : alumnos) {
            sumaEdades += alumno.getEdad();
            if (alumno.getEdad() > mayor.getEdad()) {
                mayor = alumno;
            }
            if (alumno.getEdad() < menor.getEdad()) {
                menor = alumno;
            }
        }

        return Optional.of(new Estadisticas(
                alumnos.size(),
                (double) sumaEdades / alumnos.size(),
                mayor,
                menor));
    }

    public record Estadisticas(int total, double edadMedia, Alumno mayor, Alumno menor) {
    }
}