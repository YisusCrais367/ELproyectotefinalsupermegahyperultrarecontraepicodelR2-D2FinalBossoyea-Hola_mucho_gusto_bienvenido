/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controldeasistencia;

/**
 *
 * @author alumnog
 */
public class Materia {
    private int id;
    private String nombre;
    private String claveMateria; //por clave_materia
    private int creditos;
    private int horas_semana;
    private int semestre;

    public Materia(int id, String nombre, String claveMateria, int creditos, int horas_semana, int semestre) {
        this.id = id;
        this.nombre = nombre;
        this.claveMateria = claveMateria;
        this.creditos = creditos;
        this.horas_semana = horas_semana;
        this.semestre = semestre;
    }

    public Materia() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClaveMateria() {
        return claveMateria;
    }

    public void setClaveMateria(String claveMateria) {
        this.claveMateria = claveMateria;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getHoras_semana() {
        return horas_semana;
    }

    public void setHoras_semana(int horas_semana) {
        this.horas_semana = horas_semana;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Materia{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", claveMateria=").append(claveMateria);
        sb.append(", creditos=").append(creditos);
        sb.append(", horas_semana=").append(horas_semana);
        sb.append(", semestre=").append(semestre);
        sb.append('}');
        return sb.toString();
    }
    
    
}
