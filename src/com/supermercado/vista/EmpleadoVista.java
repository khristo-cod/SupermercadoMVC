// ===============================================
// PAQUETE: com.supermercado.vista
// ARCHIVO: EmpleadoVista.java
// ===============================================

package com.supermercado.vista;

import java.util.List;
import java.util.Scanner;

import com.supermercado.modelo.Empleado;

/**
 * Clase Vista que maneja la interfaz de usuario
 * Implementa la capa de presentación del patrón MVC
 * Gestiona la entrada y salida de datos con el usuario
 */
public class EmpleadoVista {
    
    private Scanner scanner;
    
    public EmpleadoVista() {
        scanner = new Scanner(System.in);
    }
    
    /**
     * Muestra el menú principal de la aplicación
     */
    public void mostrarMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    SISTEMA DE GESTIÓN DE EMPLEADOS");
        System.out.println("         SUPERMERCADO LA PLAZA");
        System.out.println("=".repeat(50));
        System.out.println("1. Consultar empleados por cargo");
        System.out.println("2. Ver todos los empleados");
        System.out.println("3. Ver cargos disponibles");
        System.out.println("4. Ver estadísticas generales");
        System.out.println("5. Buscar empleado por ID");
        System.out.println("0. Salir");
        System.out.println("=".repeat(50));
        System.out.print("Seleccione una opción: ");
    }
    
    /**
     * Solicita al usuario que ingrese un cargo
     * @return Cargo ingresado por el usuario
     */
    public String solicitarCargo() {
        System.out.print("\nIngrese el cargo a consultar: ");
        return scanner.nextLine();
    }
    
    /**
     * Solicita al usuario que ingrese un ID
     * @return ID ingresado por el usuario
     */
    public int solicitarId() {
        System.out.print("\nIngrese el ID del empleado: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            return id;
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
            return -1;
        }
    }
    
    /**
     * Muestra la lista de empleados en formato tabular
     * @param empleados Lista de empleados a mostrar
     * @param titulo Título de la consulta
     */
    public void mostrarEmpleados(List<Empleado> empleados, String titulo) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("  " + titulo.toUpperCase());
        System.out.println("=".repeat(80));
        
        if (empleados.isEmpty()) {
            System.out.println("No se encontraron empleados con los criterios especificados.");
            System.out.println("=".repeat(80));
            return;
        }
        
        // Encabezados de la tabla
        System.out.printf("%-5s %-15s %-15s %-12s %-15s %-12s%n",
                         "ID", "NOMBRE", "APELLIDO", "CARGO", "DEPARTAMENTO", "SALARIO");
        System.out.println("-".repeat(80));
        
        // Datos de empleados
        for (Empleado emp : empleados) {
            System.out.printf("%-5d %-15s %-15s %-12s %-15s $%-11.0f%n",
                            emp.getId(),
                            emp.getNombre(),
                            emp.getApellido(),
                            emp.getCargo(),
                            emp.getDepartamento(),
                            emp.getSalario());
        }
        
        System.out.println("=".repeat(80));
        System.out.println("Total de empleados encontrados: " + empleados.size());
        System.out.println("=".repeat(80));
    }
    
    /**
     * Muestra un empleado específico con formato detallado
     * @param empleado Empleado a mostrar
     */
    public void mostrarEmpleadoDetalle(Empleado empleado) {
        if (empleado == null) {
            System.out.println("\n❌ No se encontró un empleado con ese ID.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         DETALLE DEL EMPLEADO");
        System.out.println("=".repeat(50));
        System.out.println("ID: " + empleado.getId());
        System.out.println("Nombre completo: " + empleado.getNombreCompleto());
        System.out.println("Cargo: " + empleado.getCargo());
        System.out.println("Departamento: " + empleado.getDepartamento());
        System.out.println("Salario: $" + String.format("%.0f", empleado.getSalario()));
        System.out.println("=".repeat(50));
    }
    
    /**
     * Muestra la lista de cargos disponibles
     * @param cargos Lista de cargos únicos
     */
    public void mostrarCargosDisponibles(List<String> cargos) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("      CARGOS DISPONIBLES");
        System.out.println("=".repeat(40));
        
        for (int i = 0; i < cargos.size(); i++) {
            System.out.println((i + 1) + ". " + cargos.get(i));
        }
        
        System.out.println("=".repeat(40));
        System.out.println("Total de cargos: " + cargos.size());
        System.out.println("=".repeat(40));
    }
    
    /**
     * Muestra estadísticas generales del sistema
     * @param stats Array con estadísticas [total empleados, total cargos]
     */
    public void mostrarEstadisticas(int[] stats) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("     ESTADÍSTICAS GENERALES");
        System.out.println("=".repeat(40));
        System.out.println("📊 Total de empleados: " + stats[0]);
        System.out.println("💼 Total de cargos únicos: " + stats[1]);
        System.out.println("🏢 Departamentos activos: Múltiples");
        System.out.println("=".repeat(40));
    }
    
    /**
     * Lee la opción seleccionada por el usuario
     * @return Opción seleccionada
     */
    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Muestra un mensaje de error
     * @param mensaje Mensaje de error a mostrar
     */
    public void mostrarError(String mensaje) {
        System.out.println("\n❌ ERROR: " + mensaje);
    }
    
    /**
     * Muestra un mensaje de información
     * @param mensaje Mensaje informativo
     */
    public void mostrarMensaje(String mensaje) {
        System.out.println("\n✅ " + mensaje);
    }
    
    /**
     * Pausa la ejecución hasta que el usuario presione Enter
     */
    public void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
    
    /**
     * Muestra mensaje de despedida
     */
    public void mostrarDespedida() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   ¡Gracias por usar el sistema!");
        System.out.println("     SUPERMERCADO LA PLAZA");
        System.out.println("=".repeat(50));
    }
}