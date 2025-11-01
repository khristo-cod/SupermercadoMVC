package com.supermercado.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import com.supermercado.modelo.Empleado;
import com.supermercado.modelo.EmpleadoService;
import com.supermercado.vista.EmpleadoVistaGUI;

/**
 * Clase Controlador GUI que implementa la lógica de control del patrón MVC
 * para la interfaz gráfica con Swing
 * Actúa como intermediario entre el Modelo y la Vista GUI
 * Gestiona los eventos de la interfaz gráfica
 */
public class EmpleadoControladorGUI {
    
    private EmpleadoService empleadoService;
    private EmpleadoVistaGUI vistaGUI;
    
    /**
     * Constructor que inicializa el servicio de empleados y la vista GUI
     */
    public EmpleadoControladorGUI() {
        empleadoService = new EmpleadoService();
        vistaGUI = new EmpleadoVistaGUI();
        configurarEventos();
        inicializar();
    }
    
    /**
     * Configura todos los event listeners de la interfaz gráfica
     */
    private void configurarEventos() {
        
        // Evento: Consultar empleados por cargo
        vistaGUI.setConsultarPorCargoListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarEmpleadosPorCargo();
            }
        });
        
        // Evento: Ver todos los empleados
        vistaGUI.setVerTodosListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarTodosLosEmpleados();
            }
        });
        
        // Evento: Ver cargos disponibles
        vistaGUI.setVerCargosListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarCargosDisponibles();
            }
        });
        
        // Evento: Ver estadísticas
        vistaGUI.setEstadisticasListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarEstadisticas();
            }
        });
        
        // Evento: Buscar empleado por ID
        vistaGUI.setBuscarPorIdListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarEmpleadoPorId();
            }
        });
        
        // Evento: Limpiar resultados
        vistaGUI.setLimpiarListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaGUI.limpiarResultados();
                vistaGUI.mostrarMensaje("Resultados limpiados correctamente");
            }
        });
    }
    
    /**
     * Inicializa la aplicación GUI
     */
    private void inicializar() {
        try {
            // Cargar cargos disponibles al inicio
            List<String> cargos = empleadoService.obtenerCargosDisponibles();
            vistaGUI.mostrarCargosDisponibles(cargos);
            
            // Mostrar mensaje de bienvenida
            vistaGUI.mostrarMensaje("¡Bienvenido al Sistema de Gestión de Empleados!\n" +
                                  "Patrón MVC implementado con interfaz gráfica.");
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al inicializar la aplicación: " + e.getMessage());
        }
    }
    
    /**
     * Inicia la aplicación mostrando la ventana principal
     */
    public void iniciarAplicacion() {
        vistaGUI.mostrar();
    }
    
    /**
     * Maneja la consulta de empleados por cargo específico
     */
    private void consultarEmpleadosPorCargo() {
        try {
            String cargo = vistaGUI.obtenerCargo();
            
            if (cargo == null || cargo.trim().isEmpty()) {
                vistaGUI.mostrarError("Debe ingresar un cargo válido o seleccionarlo de la lista.");
                return;
            }
            
            // Consultar empleados por cargo
            List<Empleado> empleadosEncontrados = empleadoService.consultarEmpleadosPorCargo(cargo);
            
            // Mostrar resultados
            String titulo = "Empleados con cargo: " + cargo;
            vistaGUI.mostrarEmpleados(empleadosEncontrados, titulo);
            
            // Mostrar información adicional
            if (!empleadosEncontrados.isEmpty()) {
                long cantidad = empleadoService.contarEmpleadosPorCargo(cargo);
                vistaGUI.mostrarMensaje("Se encontraron " + cantidad + " empleado(s) con el cargo: " + cargo);
            } else {
                vistaGUI.mostrarError("No se encontraron empleados con el cargo: " + cargo);
            }
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al consultar empleados por cargo: " + e.getMessage());
        }
    }
    
    /**
     * Muestra todos los empleados registrados en el sistema
     */
    private void mostrarTodosLosEmpleados() {
        try {
            List<Empleado> todosLosEmpleados = empleadoService.obtenerTodosLosEmpleados();
            vistaGUI.mostrarEmpleados(todosLosEmpleados, "Todos los empleados del supermercado");
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al obtener la lista de empleados: " + e.getMessage());
        }
    }
    
    /**
     * Muestra todos los cargos únicos disponibles en el sistema
     */
    private void mostrarCargosDisponibles() {
        try {
            List<String> cargos = empleadoService.obtenerCargosDisponibles();
            vistaGUI.mostrarCargosDisponibles(cargos);
            
            // Mostrar información adicional en mensaje
            StringBuilder mensaje = new StringBuilder();
            mensaje.append("Distribución de empleados por cargo:\n\n");
            
            for (String cargo : cargos) {
                long cantidad = empleadoService.contarEmpleadosPorCargo(cargo);
                mensaje.append("• ").append(cargo).append(": ").append(cantidad).append(" empleado(s)\n");
            }
            
            vistaGUI.mostrarMensaje(mensaje.toString());
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al obtener los cargos disponibles: " + e.getMessage());
        }
    }
    
    /**
     * Muestra las estadísticas generales del sistema
     */
    private void mostrarEstadisticas() {
        try {
            int[] estadisticas = empleadoService.obtenerEstadisticas();
            vistaGUI.mostrarEstadisticas(estadisticas);
            
            // Información adicional
            String mensaje = String.format(
                "Estadísticas del Sistema:\n\n" +
                "📊 Total de empleados: %d\n" +
                "💼 Cargos únicos: %d\n" +
                "🏢 Departamentos: Múltiples\n" +
                "📈 Sistema: Operativo\n\n" +
                "El sistema está funcionando correctamente.",
                estadisticas[0], estadisticas[1]
            );
            
            vistaGUI.mostrarMensaje(mensaje);
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al obtener las estadísticas: " + e.getMessage());
        }
    }
    
    /**
     * Busca y muestra un empleado específico por su ID
     */
    private void buscarEmpleadoPorId() {
        try {
            String idTexto = vistaGUI.obtenerIdTexto();
            
            if (idTexto.isEmpty()) {
                vistaGUI.mostrarError("Debe ingresar un ID válido.");
                return;
            }
            
            int id;
            try {
                id = Integer.parseInt(idTexto);
            } catch (NumberFormatException e) {
                vistaGUI.mostrarError("El ID debe ser un número válido.");
                return;
            }
            
            if (id <= 0) {
                vistaGUI.mostrarError("El ID debe ser un número positivo.");
                return;
            }
            
            Empleado empleadoEncontrado = empleadoService.buscarEmpleadoPorId(id);
            
            if (empleadoEncontrado != null) {
                vistaGUI.mostrarEmpleadoDetalle(empleadoEncontrado);
                
                String mensaje = String.format(
                    "Empleado encontrado:\n\n" +
                    "🆔 ID: %d\n" +
                    "👤 Nombre: %s\n" +
                    "💼 Cargo: %s\n" +
                    "🏢 Departamento: %s\n" +
                    "💰 Salario: $%.0f",
                    empleadoEncontrado.getId(),
                    empleadoEncontrado.getNombreCompleto(),
                    empleadoEncontrado.getCargo(),
                    empleadoEncontrado.getDepartamento(),
                    empleadoEncontrado.getSalario()
                );
                
                vistaGUI.mostrarMensaje(mensaje);
            } else {
                vistaGUI.mostrarError("No se encontró ningún empleado con el ID: " + id);
            }
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error al buscar empleado: " + e.getMessage());
        }
    }
    
    /**
     * Método para realizar pruebas automatizadas de la aplicación GUI
     */
    public void ejecutarPruebas() {
        try {
            vistaGUI.mostrarMensaje("Iniciando pruebas automatizadas...");
            
            // Prueba 1: Mostrar todos los empleados
            mostrarTodosLosEmpleados();
            Thread.sleep(1000);
            
            // Prueba 2: Mostrar estadísticas
            mostrarEstadisticas();
            Thread.sleep(1000);
            
            // Prueba 3: Mostrar cargos
            mostrarCargosDisponibles();
            
            vistaGUI.mostrarMensaje("Pruebas completadas exitosamente");
            
        } catch (Exception e) {
            vistaGUI.mostrarError("Error durante las pruebas: " + e.getMessage());
        }
    }
}