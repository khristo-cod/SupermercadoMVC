// ===============================================
// PAQUETE: com.supermercado.modelo
// ARCHIVO: Empleado.java
// ===============================================

package com.supermercado.modelo;

/**
 * Clase que representa el modelo de negocio para un Empleado del supermercado
 * Implementa los atributos y métodos necesarios para gestionar la información
 * de los empleados según el patrón MVC
 */
public class Empleado {
    
    // Atributos del empleado
    private int id;
    private String nombre;
    private String apellido;
    private String cargo;
    private double salario;
    private String departamento;
    
    // Constructor vacío
    public Empleado() {
    }
    
    // Constructor con parámetros
    public Empleado(int id, String nombre, String apellido, String cargo, 
                   double salario, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.salario = salario;
        this.departamento = departamento;
    }
    
    // Métodos getters y setters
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
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    // Método toString para mostrar información del empleado
    @Override
    public String toString() {
        return String.format("ID: %d | %s %s | Cargo: %s | Departamento: %s | Salario: $%.2f",
                           id, nombre, apellido, cargo, departamento, salario);
    }
    
    // Método para obtener nombre completo
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}