

// ===============================================
// PAQUETE: com.supermercado.controlador
// ARCHIVO: SupermercadoApp.java
// ===============================================

package com.supermercado.controlador;

/**
 * Clase principal que inicia la aplicación
 * Implementa el patrón MVC para gestión de empleados de supermercado
 * 
 * Este proyecto demuestra:
 * - Implementación del patrón Modelo-Vista-Controlador (MVC)
 * - Separación de responsabilidades entre capas
 * - Consultas de empleados por cargo
 * - Manejo de excepciones y validaciones
 * - Interfaz de usuario por consola
 * 
 * Autor: [Tu nombre]
 * Curso: Ingeniería de Software
 * Fecha: [Fecha actual]
 */
public class SupermercadoApp {
    
    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        
        // Mostrar información del proyecto
        mostrarInformacionProyecto();
        
        try {
            // Crear instancia del controlador
            EmpleadoControlador controlador = new EmpleadoControlador();
            
            // Verificar argumentos para modo de pruebas
            if (args.length > 0 && args[0].equals("--test")) {
                System.out.println("Ejecutando en modo de pruebas...\n");
                controlador.ejecutarPruebas();
                System.out.println("\nCambiando a modo normal...");
            }
            
            // Iniciar la aplicación principal
            controlador.iniciarAplicacion();
            
        } catch (Exception e) {
            System.err.println("❌ Error crítico en la aplicación: " + e.getMessage());
            System.err.println("La aplicación se cerrará.");
            e.printStackTrace();
        } finally {
            System.out.println("\n🔚 Aplicación finalizada correctamente.");
        }
    }
    
    /**
     * Muestra información detallada del proyecto y tecnologías utilizadas
     */
    private static void mostrarInformacionProyecto() {
        System.out.println("╔" + "═".repeat(60) + "╗");
        System.out.println("║" + centrarTexto("SISTEMA DE GESTIÓN DE EMPLEADOS", 60) + "║");
        System.out.println("║" + centrarTexto("SUPERMERCADO LA PLAZA", 60) + "║");
        System.out.println("╠" + "═".repeat(60) + "╣");
        System.out.println("║ Patrón: MVC (Modelo-Vista-Controlador)              ║");
        System.out.println("║ Lenguaje: Java " + System.getProperty("java.version") + "                                    ║");
        System.out.println("║ IDE: Eclipse 2025-03                                ║");
        System.out.println("║ Funcionalidad: Consulta empleados por cargo         ║");
        System.out.println("╚" + "═".repeat(60) + "╝");
        System.out.println();
    }
    
    /**
     * Centra un texto dentro de un ancho específico
     * @param texto Texto a centrar
     * @param ancho Ancho total disponible
     * @return Texto centrado con espacios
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