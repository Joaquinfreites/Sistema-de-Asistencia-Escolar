package org.example.presentia.model;

import jakarta.persistence.Lob;

import java.util.ArrayList;
import java.util.List;

public class Colegio {
    private String nombre;
    @Lob
    private byte[] logo;
    private String logoTipo;
    private List<Curso> cursos =  new ArrayList<>();
    private CicloLectivo cicloLectivo;

    public Colegio(String nombre, byte[] logo, String logoTipo, List<Curso> cursos, CicloLectivo cicloLectivo) {
        this.nombre = nombre;
        this.logo = logo;
        this.logoTipo = logoTipo;
        this.cursos = cursos;
        this.cicloLectivo = cicloLectivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public byte[] getLogo() {
        return logo;
    }

    public void setLogo(byte[] logo) {
        this.logo = logo;
    }

    public String getLogoTipo() {
        return logoTipo;
    }

    public void setLogoTipo(String logoTipo) {
        this.logoTipo = logoTipo;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

    public CicloLectivo getCicloLectivo() {
        return cicloLectivo;
    }

    public void setCicloLectivo(CicloLectivo cicloLectivo) {
        this.cicloLectivo = cicloLectivo;
    }

    public Curso crearCurso(Integer anio, String division, String turno,
                            List<Alumno> alumnos, List<Materia> materias){
        Curso cursoNuevo = new Curso(anio, division,turno,alumnos,materias);
        return cursoNuevo;
    }

    public void eliminarCurso(Integer anio, String division, String turno){
        for (Curso curso : cursos) {
            if (curso.getAnio().equals(anio) && curso.getDivision().equals(division) && curso.getTurno().equals(turno)) {
                cursos.remove(curso);
            }
        }
    }
    // Queda pendiente continuar en curso
    public void moverAlumno (Alumno alumno){
    }

}

