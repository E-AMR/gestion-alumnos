package com.cesur.gestionalumnos.model;

/**
 * Clase alumno contiene únicamente sus atributos no realiza operaciones
 */
public class Alumno {
    private String nombre;
    private int edad;
    private String ciclo;

    /**
     * Constructor para metrizado   
     * */
    public Alumno (String nombre, int edad, String ciclo) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciclo = ciclo;
    }

    /**
     * Constructor vacío para la construcción desde el json
    */
    public Alumno() {
    }
    /**
     * Getters y setters de los atributos
    */
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public String getCiclo(){
        return ciclo;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public void setCiclo(String ciclo){
        this.ciclo = ciclo;
    }
    /**
     * Override para imprimir el alumno 
     */
    @Override
    public String toString(){
        return nombre + " - " + edad + " años - " + ciclo;
    }

}
