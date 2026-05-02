/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicando.para.el.examen;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author marantonio55
 */
public class Paciente {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String tipoDocumento;
    private String nroDocumento;
    private LocalDate fechaNacimiento;
    private String tipoSangre;
    private String alergias;
    private String celular;
    private String correo;

    public Paciente() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }
    

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEdad()
    {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
    
    public String mostrarDatos()// usando el metodo de devolver string 
    {
        return "Paciente: " + nombre + " " + apellidoPaterno + " " + apellidoMaterno +
               "\nDocumento: " + tipoDocumento + " - " + nroDocumento +
               "\nFecha de Nacimiento: " + fechaNacimiento + 
               "\nEdad: " + getEdad() +
               "\nTipo de Sangre: " + tipoSangre + 
               "\nAlergias: " + alergias +
               "\nCelular: " + celular +
               "\nCorreo: " + correo;
    
    }
    
    
    
}
