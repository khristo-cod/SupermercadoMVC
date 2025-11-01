package com.supermercado.controlador;

import javax.swing.*;

/**
 * Clase principal que permite elegir entre interfaz de consola y interfaz gráfica
 * Demuestra la flexibilidad del patrón MVC al poder cambiar la Vista
 * manteniendo intactos el Modelo y el Controlador
 */
public class SupermercadoAppDual {
    
    public static void main(String[] args) {
        
        
        
        // Mostrar información del proyecto
        mostrarInformacionProyecto();
        
        // Permitir al usuario elegir la interfaz
        int opcion = mostrarSelectorInterfaz();
        
        try {
            switch (opcion) {
                case 0: // Interfaz Gráfica (GUI)
                    iniciarInterfazGrafica();
                    break;
                case 1: // Interfaz de Consola
                    iniciarInterfazConsola();
                    break;
                case 2: // Ambas interfaces
                    iniciarAmbasInterfaces();
                    break;
                default:
                    System.out.println("Opción no válida. Iniciando interfaz gráfica por defecto...");
                    iniciarInterfazGrafica();
                    break;
            }
            
        } catch (Exception e) {
            System.err.println("Error crítico en la aplicación: " + e.getMessage());
            e.printStackTrace();
            
            // Mostrar error en GUI también
            JOptionPane.showMessageDialog(null, 
                "Error crítico: " + e.getMessage(), 
                "Error de Sistema", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Muestra un diálogo para seleccionar el tipo de interfaz
     */
    private static int mostrarSelectorInterfaz() {
        String[] opciones = {
            "🖥️  Interfaz Gráfica (Recomendado)",
            "⌨️  Interfaz de Consola",
            "🔀 Ambas Interfaces"
        };
        
        String mensaje = """
            Seleccione el tipo de interfaz que desea usar:
            
            • Interfaz Gráfica: Moderna, fácil de usar, con tablas y botones
            • Interfaz de Consola: Tradicional, usando texto en la consola
            • Ambas: Abre ambas interfaces simultáneamente
            """;
        
        int seleccion = JOptionPane.showOptionDialog(
            null,
            mensaje,
            "Sistema de Gestión de Empleados - Selector de Interfaz",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        // Si el usuario cancela, usar interfaz gráfica por defecto
        return seleccion == -1 ? 0 : seleccion;
    }
    
    /**
     * Inicia la aplicación con interfaz gráfica
     */
    private static void iniciarInterfazGrafica() {
        System.out.println("🖥️ Iniciando interfaz gráfica...");
        
        SwingUtilities.invokeLater(() -> {
            try {
                EmpleadoControladorGUI controladorGUI = new EmpleadoControladorGUI();
                controladorGUI.iniciarAplicacion();
                
                System.out.println("✅ Interfaz gráfica iniciada correctamente");
                
            } catch (Exception e) {
                System.err.println("❌ Error al iniciar interfaz gráfica: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Inicia la aplicación con interfaz de consola
     */
    private static void iniciarInterfazConsola() {
        System.out.println("⌨️ Iniciando interfaz de consola...");
        
        try {
            EmpleadoControlador controladorConsola = new EmpleadoControlador();
            controladorConsola.iniciarAplicacion();
            
        } catch (Exception e) {
            System.err.println("❌ Error al iniciar interfaz de consola: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Inicia ambas interfaces simultáneamente
     */
    private static void iniciarAmbasInterfaces() {
        System.out.println("🔀 Iniciando ambas interfaces...");
        
        // Iniciar interfaz gráfica en hilo separado
        SwingUtilities.invokeLater(() -> {
            try {
                EmpleadoControladorGUI controladorGUI = new EmpleadoControladorGUI();
                controladorGUI.iniciarAplicacion();
                System.out.println("✅ Interfaz gráfica iniciada");
            } catch (Exception e) {
                System.err.println("❌ Error en interfaz gráfica: " + e.getMessage());
            }
        });
        
        // Pequeña pausa para que la GUI se cargue
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Iniciar interfaz de consola
        try {
            System.out.println("✅ Interfaz de consola iniciada");
            EmpleadoControlador controladorConsola = new EmpleadoControlador();
            controladorConsola.iniciarAplicacion();
            
        } catch (Exception e) {
            System.err.println("❌ Error en interfaz de consola: " + e.getMessage());
        }
    }
    
    /**
     * Muestra información detallada del proyecto
     */
    private static void mostrarInformacionProyecto() {
        System.out.println("╔" + "═".repeat(65) + "╗");
        System.out.println("║" + centrarTexto("SISTEMA DE GESTIÓN DE EMPLEADOS", 65) + "║");
        System.out.println("║" + centrarTexto("SUPERMERCADO LA PLAZA", 65) + "║");
        System.out.println("║" + centrarTexto("VERSIÓN DUAL: CONSOLA + GUI", 65) + "║");
        System.out.println("╠" + "═".repeat(65) + "╣");
        System.out.println("║ Patrón: MVC (Modelo-Vista-Controlador)                 ║");
        System.out.println("║ Lenguaje: Java " + System.getProperty("java.version") + "                                       ║");
        System.out.println("║ IDE: Eclipse 2025-03                                   ║");
        System.out.println("║ Interfaces: Consola + Swing GUI                        ║");
        System.out.println("║ Funcionalidad: Consulta empleados por cargo            ║");
        System.out.println("╚" + "═".repeat(65) + "╝");
        System.out.println();
    }
    
    /**
     * Centra un texto dentro de un ancho específico
     */
    private static String centrarTexto(String texto, int ancho) {
        int espacios = (ancho - texto.length()) / 2;
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < espacios; i++) {
            resultado.append(" ");
        }
        
        resultado.append(texto);
        
        while (resultado.length() < ancho) {
            resultado.append(" ");
        }
        
        return resultado.toString();
    }
}