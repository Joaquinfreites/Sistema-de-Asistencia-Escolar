package org.example.presentia.model;

import java.time.LocalDate;

public class Alumno {
    private String nombre;
    private String apellido;
    private String dni;
    private String emailTutor;
    private CalendarioAsistencia calendarioAsistencia;

    public Alumno(String nombre, String apellido, String dni, String emailTutor) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.emailTutor = emailTutor;
    }

    public Alumno(String nombre, String apellido, String dni, String emailTutor, CalendarioAsistencia calendarioAsistencia) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.emailTutor = emailTutor;
        this.calendarioAsistencia = calendarioAsistencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmailTutor() {
        return emailTutor;
    }

    public void setEmailTutor(String emailTutor) {
        this.emailTutor = emailTutor;
    }

    public CalendarioAsistencia getCalendarioAsistencia() {
        return calendarioAsistencia;
    }

    public void setCalendarioAsistencia(CalendarioAsistencia calendarioAsistencia) {
        this.calendarioAsistencia = calendarioAsistencia;
    }

    public CalendarioAsistencia crearCalendarioAsistencia(LocalDate fechaUltimaActualizacion) {
        CalendarioAsistencia calendario = new CalendarioAsistencia(fechaUltimaActualizacion);
        return calendario;
    }
}

