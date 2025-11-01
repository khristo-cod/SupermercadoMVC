package com.supermercado.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase de servicio que maneja la lógica de negocio para los empleados
 * Simula una base de datos con datos predefinidos
 * Implementa operaciones CRUD y consultas específicas por cargo
 */
public class EmpleadoService {
    
    private List<Empleado> empleados;
    
    public EmpleadoService() {
        empleados = new ArrayList<>();
        inicializarDatos();
    }
    
    /**
     * Inicializa la lista de empleados con datos de ejemplo
     * Simula diferentes cargos típicos de un supermercado
     */
    private void inicializarDatos() {
        empleados.add(new Empleado(1, "Ana", "García", "Cajero", 850000, "Cajas"));
        empleados.add(new Empleado(2, "Carlos", "Rodríguez", "Supervisor", 1200000, "Administración"));
        empleados.add(new Empleado(3, "María", "López", "Reponedor", 750000, "Almacén"));
        empleados.add(new Empleado(4, "Juan", "Martínez", "Cajero", 850000, "Cajas"));
        empleados.add(new Empleado(5, "Laura", "Fernández", "Carnicero", 950000, "Carnicería"));
        empleados.add(new Empleado(6, "Pedro", "González", "Panadero", 900000, "Panadería"));
        empleados.add(new Empleado(7, "Sofia", "Ruiz", "Supervisor", 1200000, "Ventas"));
        empleados.add(new Empleado(8, "Miguel", "Torres", "Reponedor", 750000, "Almacén"));
        empleados.add(new Empleado(9, "Carmen", "Jiménez", "Gerente", 2000000, "Administración"));
        empleados.add(new Empleado(10, "Roberto", "Morales", "Seguridad", 800000, "Seguridad"));
    }
    
    /**
     * Obtiene todos los empleados
     * @return Lista completa de empleados
     */
    public List<Empleado> obtenerTodosLosEmpleados() {
        return new ArrayList<>(empleados);
    }
    
    /**
     * Consulta empleados por cargo específico
     * @param cargo Cargo a buscar
     * @return Lista de empleados que tienen ese cargo
     */
    public List<Empleado> consultarEmpleadosPorCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return empleados.stream()
                       .filter(emp -> emp.getCargo().equalsIgnoreCase(cargo.trim()))
                       .collect(Collectors.toList());
    }
    
    /**
     * Obtiene todos los cargos únicos disponibles
     * @return Lista de cargos únicos
     */
    public List<String> obtenerCargosDisponibles() {
        return empleados.stream()
                       .map(Empleado::getCargo)
                       .distinct()
                       .sorted()
                       .collect(Collectors.toList());
    }
    
    /**
     * Busca un empleado por ID
     * @param id ID del empleado
     * @return Empleado encontrado o null si no existe
     */
    public Empleado buscarEmpleadoPorId(int id) {
        return empleados.stream()
                       .filter(emp -> emp.getId() == id)
                       .findFirst()
                       .orElse(null);
    }
    
    /**
     * Obtiene la cantidad de empleados por cargo
     * @param cargo Cargo a contar
     * @return Número de empleados con ese cargo
     */
    public long contarEmpleadosPorCargo(String cargo) {
        return empleados.stream()
                       .filter(emp -> emp.getCargo().equalsIgnoreCase(cargo))
                       .count();
    }
    
    /**
     * Obtiene estadísticas generales de empleados
     * @return Array con [total empleados, total cargos únicos]
     */
    public int[] obtenerEstadisticas() {
        int totalEmpleados = empleados.size();
        int totalCargos = (int) empleados.stream()
                                        .map(Empleado::getCargo)
                                        .distinct()
                                        .count();
        return new int[]{totalEmpleados, totalCargos};
    }
}