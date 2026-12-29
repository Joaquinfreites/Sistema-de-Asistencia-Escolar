package org.example.presentia.model;

import java.util.ArrayList;
import java.util.List;

public class Cargo {
    private String nombre;
    private String departamento;
    private TipoCargo preceptor;
    private TipoCargo profesor;
    private Usuario usuario;
    private List<Colegio> colegios = new ArrayList<>();
    private List<Curso> cursos = new ArrayList<>();
    private List<Materia> materias = new ArrayList<>();

    public Cargo(String nombre, String departamento, TipoCargo preceptor, TipoCargo profesor, Usuario usuario, List<Colegio> colegios, List<Curso> cursos, List<Materia> materias) {
        if (preceptor == null &&  profesor == null) {
            throw new IllegalArgumentException("El cargo debe tener al menos un preceptor o profesor).");
        }
        this.nombre = nombre;
        this.departamento = departamento;
        this.preceptor = preceptor;
        this.profesor = profesor;
        this.usuario = usuario;
        this.colegios = colegios;
        this.cursos = cursos;
        this.materias = materias;
    }

    // Quedaría pendiente ver si se espera que sea para preceptor y profesor
    // o para mínimo preceptor
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public TipoCargo getPreceptor() {
        return preceptor;
    }

    public void setPreceptor(TipoCargo preceptor) {
        if (preceptor == null &&  profesor == null) {
            throw new IllegalArgumentException("No se puede quitar preceptor si el cargo tampoco tiene profesor.");
        }
        this.preceptor = preceptor;
    }

    public TipoCargo getProfesor() {
        return profesor;
    }

    public void setProfesor(TipoCargo profesor) {
        if (preceptor == null &&  profesor == null) {
            throw new IllegalArgumentException("No se puede quitar profesor si el cargo tampoco tiene preceptor.");
        }
        this.profesor = profesor;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Colegio> getColegios() {
        return colegios;
    }

    public void setColegios(List<Colegio> colegios) {
        this.colegios = colegios;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    public boolean esTuUsuario(Usuario usuario){
        if(this.usuario.equals(usuario)){
            return true;
        }else {
            return false;
        }
    }

    public boolean esTuTipoCargo(TipoCargo tipoCargo){
        if(this.profesor.equals(tipoCargo) || this.preceptor.equals(tipoCargo)){
            return true;
        }
        return false;
    }

    public boolean sosProfesor(){
        if (this.profesor != null){
            return true;
        }
        return false;
    }

    public boolean sosPreceptor(){
        if (this.preceptor != null){
            return true;
        }
        return false;
    }
}

