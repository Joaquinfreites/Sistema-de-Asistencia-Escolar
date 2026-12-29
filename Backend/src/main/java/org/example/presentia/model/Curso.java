package org.example.presentia.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Curso {
    private Integer anio;
    private String division;
    private String turno;
    private List<Alumno> alumnos =  new ArrayList<>();
    private List<Materia> materias =  new ArrayList<>();

    public Curso(Integer anio, String division, String turno, List<Alumno> alumnos, List<Materia> materias) {
        this.anio = anio;
        this.division = division;
        this.turno = turno;
        this.alumnos = alumnos;
        this.materias = materias;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public List<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    public void crearAlumno(String nombre, String apellido, String dni, String emailTutor){
        Alumno alumno = new Alumno(nombre, apellido, dni, emailTutor);
        LocalDate fechaUltimaActualizacion = LocalDate.now();
        CalendarioAsistencia calendario = alumno.crearCalendarioAsistencia(fechaUltimaActualizacion);
        alumno.setCalendarioAsistencia(calendario);
        this.alumnos.add(alumno);
    }
}
