package org.ejercicio.SistemaPYC;

public class Estudiante{

    private String nombre;
    private Curso curso;

    public Estudiante(){
        this.nombre = "NA";
        this.curso="No asignado";
    }

    public Estudiante(String nombre, Curso curso){
        this.nombre = nombre;
        this.curso=curso;
    }

    public Estudiante(String nombre){
        this.nombre=nombre;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre( String nombre){
        this.nombre=nombre;
    }

    public String getCurso(){
        return curso;
    }

    public void setCurso( String curso){
        this.curso=curso;
    }

    public void getInfoEstudiante(nombre curso){
        System.out.println("Nombre: "+nombre+"Curso: "+curso);
    }

    
}  