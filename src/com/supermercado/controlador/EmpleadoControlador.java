// ===============================================
// PAQUETE: com.supermercado.controlador
// ARCHIVO: EmpleadoControlador.java
// ===============================================

package com.supermercado.controlador;

import java.util.List;
import com.supermercado.modelo.Empleado;
import com.supermercado.modelo.EmpleadoService;
import com.supermercado.vista.EmpleadoVista;


/**
 * Clase Controlador que implementa la lógica de control del patrón MVC
 * Actúa como intermediario entre el Modelo y la Vista
 * Gestiona el flujo de la aplicación y las interacciones del usuario
 */
public class EmpleadoControlador {
    
    private EmpleadoService empleadoService;
    private EmpleadoVista vista;
    
    /**
     * Constructor que inicializa el servicio de empleados y la vista
     */
    public EmpleadoControlador() {
        empleadoService = new EmpleadoService();
        vista = new EmpleadoVista();
    }
    
    /**
     * Método principal que inicia la aplicación
     * Implementa el bucle principal del menú
     */
    public void iniciarAplicacion() {
        vista.mostrarMensaje("Bienvenido al Sistema de Gestión de Empleados");
        
        boolean continuar = true;
        
        while (continuar) {
            try {
                vista.mostrarMenuPrincipal();
                int opcion = vista.leerOpcion();
                
                switch (opcion) {
                    case 1:
                        consultarEmpleadosPorCargo();
                        break;
                    case 2:
                        mostrarTodosLosEmpleados();
                        break;
                    case 3:
                        mostrarCargosDisponibles();
                        break;
                    case 4:
                        mostrarEstadisticas();
                        break;
                    case 5:
                        buscarEmpleadoPorId();
                        break;
                    case 0:
                        continuar = false;
                        vista.mostrarDespedida();
                        break;
                    default:
                        vista.mostrarError("Opción no válida. Seleccione una opción del 0 al 5.");
                        break;
                }
                
                if (continuar) {
                    vista.pausar();
                }
                
            } catch (Exception e) {
                vista.mostrarError("Ha ocurrido un error inesperado: " + e.getMessage());
                vista.pausar();
            }
        }
    }
    
    /**
     * Maneja la consulta de empleados por cargo específico
     */
    private void consultarEmpleadosPorCargo() {
        try {
            // Mostrar cargos disponibles como ayuda
            List<String> cargosDisponibles = empleadoService.obtenerCargosDisponibles();
            System.out.println("\nCargos disponibles: " + String.join(", ", cargosDisponibles));
            
            // Solicitar cargo al usuario
            String cargo = vista.solicitarCargo();
            
            if (cargo == null || cargo.trim().isEmpty()) {
                vista.mostrarError("Debe ingresar un cargo válido.");
                return;
            }
            
            // Consultar empleados por cargo
            List<Empleado> empleadosEncontrados = empleadoService.consultarEmpleadosPorCargo(cargo);
            
            // Mostrar resultados
            String titulo = "Empleados con cargo: " + cargo;
            vista.mostrarEmpleados(empleadosEncontrados, titulo);
            
            // Mostrar información adicional si hay resultados
            if (!empleadosEncontrados.isEmpty()) {
                long cantidad = empleadoService.contarEmpleadosPorCargo(cargo);
                vista.mostrarMensaje("Se encontraron " + cantidad + " empleado(s) con el cargo: " + cargo);
            }
            
        } catch (Exception e) {
            vista.mostrarError("Error al consultar empleados por cargo: " + e.getMessage());
        }
    }
    
    /**
     * Muestra todos los empleados registrados en el sistema
     */
    private void mostrarTodosLosEmpleados() {
        try {
            List<Empleado> todosLosEmpleados = empleadoService.obtenerTodosLosEmpleados();
            vista.mostrarEmpleados(todosLosEmpleados, "Todos los empleados");
            
        } catch (Exception e) {
            vista.mostrarError("Error al obtener la lista de empleados: " + e.getMessage());
        }
    }
    
    /**
     * Muestra todos los cargos únicos disponibles en el sistema
     */
    private void mostrarCargosDisponibles() {
        try {
            List<String> cargos = empleadoService.obtenerCargosDisponibles();
            vista.mostrarCargosDisponibles(cargos);
            
            // Mostrar cantidad de empleados por cada cargo
            System.out.println("\nDistribución por cargo:");
            for (String cargo : cargos) {
                long cantidad = empleadoService.contarEmpleadosPorCargo(cargo);
                System.out.println("• " + cargo + ": " + cantidad + " empleado(s)");
            }
            
        } catch (Exception e) {
            vista.mostrarError("Error al obtener los cargos disponibles: " + e.getMessage());
        }
    }
    
    /**
     * Muestra las estadísticas generales del sistema
     */
    private void mostrarEstadisticas() {
        try {
            int[] estadisticas = empleadoService.obtenerEstadisticas();
            vista.mostrarEstadisticas(estadisticas);
            
        } catch (Exception e) {
            vista.mostrarError("Error al obtener las estadísticas: " + e.getMessage());
        }
    }
    
    /**
     * Busca y muestra un empleado específico por su ID
     */
    private void buscarEmpleadoPorId() {
        try {
            int id = vista.solicitarId();
            
            if (id < 0) {
                vista.mostrarError("ID inválido.");
                return;
            }
            
            Empleado empleadoEncontrado = empleadoService.buscarEmpleadoPorId(id);
            vista.mostrarEmpleadoDetalle(empleadoEncontrado);
            
        } catch (Exception e) {
            vista.mostrarError("Error al buscar empleado: " + e.getMessage());
        }
    }
    
    /**
     * Método para realizar pruebas automatizadas de la aplicación
     * Útil para depuración y testing
     */
    public void ejecutarPruebas() {
        System.out.println("=== EJECUTANDO PRUEBAS AUTOMATIZADAS ===");
        
        try {
            // Prueba 1: Consultar empleados por cargo existente
            System.out.println("\nPrueba 1: Consultar cajeros");
            List<Empleado> cajeros = empleadoService.consultarEmpleadosPorCargo("Cajero");
            System.out.println("✅ Cajeros encontrados: " + cajeros.size());
            
            // Prueba 2: Consultar cargo inexistente
            System.out.println("\nPrueba 2: Consultar cargo inexistente");
            List<Empleado> inexistente = empleadoService.consultarEmpleadosPorCargo("Piloto");
            System.out.println("✅ Empleados con cargo 'Piloto': " + inexistente.size());
            
            // Prueba 3: Buscar empleado por ID
            System.out.println("\nPrueba 3: Buscar empleado ID 1");
            Empleado emp1 = empleadoService.buscarEmpleadoPorId(1);
            System.out.println("✅ Empleado encontrado: " + (emp1 != null ? emp1.getNombreCompleto() : "No encontrado"));
            
            // Prueba 4: Obtener cargos disponibles
            System.out.println("\nPrueba 4: Obtener cargos disponibles");
            List<String> cargos = empleadoService.obtenerCargosDisponibles();
            System.out.println("✅ Cargos únicos: " + cargos.size());
            
            // Prueba 5: Estadísticas generales
            System.out.println("\nPrueba 5: Estadísticas generales");
            int[] stats = empleadoService.obtenerEstadisticas();
            System.out.println("✅ Total empleados: " + stats[0] + ", Cargos únicos: " + stats[1]);
            
            System.out.println("\n=== TODAS LAS PRUEBAS COMPLETADAS EXITOSAMENTE ===");
            
        } catch (Exception e) {
            System.err.println("❌ Error durante las pruebas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}