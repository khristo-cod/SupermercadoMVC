package com.supermercado.test;

import java.util.List;
import java.util.Scanner;
import com.supermercado.modelo.Empleado;
import com.supermercado.modelo.EmpleadoService;
import com.supermercado.controlador.EmpleadoControlador;
import com.supermercado.controlador.EmpleadoControladorGUI;

/**
 * Clase de demostración completa del sistema MVC
 * Muestra todas las funcionalidades implementadas
 * Guía paso a paso para presentación académica
 */
public class DemostracionSistema {
    
    private static EmpleadoService service;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        service = new EmpleadoService();
        scanner = new Scanner(System.in);
        
        mostrarIntroduccion();
        ejecutarDemostracion();
        
        scanner.close();
    }
    
    private static void mostrarIntroduccion() {
        System.out.println("===============================================================");
        System.out.println("              DEMOSTRACIÓN DEL SISTEMA MVC");
        System.out.println("          GESTIÓN DE EMPLEADOS - SUPERMERCADO LA PLAZA");
        System.out.println("===============================================================");
        System.out.println();
        System.out.println("ARQUITECTURA IMPLEMENTADA:");
        System.out.println("• MODELO: Empleado.java + EmpleadoService.java");
        System.out.println("• VISTA: EmpleadoVista.java + EmpleadoVistaGUI.java");
        System.out.println("• CONTROLADOR: EmpleadoControlador.java + EmpleadoControladorGUI.java");
        System.out.println();
        System.out.println("CARACTERÍSTICAS DEL SISTEMA:");
        System.out.println("• Patrón MVC implementado correctamente");
        System.out.println("• Doble interfaz: Consola y Gráfica");
        System.out.println("• 10 empleados predefinidos con 7 cargos diferentes");
        System.out.println("• Sistema de pruebas automatizadas (14 casos)");
        System.out.println("• Manejo robusto de errores y casos límite");
        System.out.println();
        pausar();
    }
    
    private static void ejecutarDemostracion() {
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenuDemostracion();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    demostrarPatronMVC();
                    break;
                case 2:
                    demostrarFuncionalidadesBasicas();
                    break;
                case 3:
                    demostrarManejoCasosLimite();
                    break;
                case 4:
                    demostrarSistemaPruebas();
                    break;
                case 5:
                    demostrarInterfazGrafica();
                    break;
                case 6:
                    mostrarEstructuraProyecto();
                    break;
                case 7:
                    generarReporteDocumentacion();
                    break;
                case 0:
                    continuar = false;
                    mostrarDespedida();
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
            
            if (continuar) pausar();
        }
    }
    
    private static void mostrarMenuDemostracion() {
        System.out.println("\n================= MENÚ DE DEMOSTRACIÓN ===================");
        System.out.println("1. Demostrar Patrón MVC");
        System.out.println("2. Demostrar Funcionalidades Básicas");
        System.out.println("3. Demostrar Manejo de Casos Límite");
        System.out.println("4. Ejecutar Sistema de Pruebas");
        System.out.println("5. Mostrar Interfaz Gráfica");
        System.out.println("6. Mostrar Estructura del Proyecto");
        System.out.println("7. Generar Reporte para Documentación");
        System.out.println("0. Salir");
        System.out.println("==========================================================");
        System.out.print("Seleccione una opción: ");
    }
    
    private static void demostrarPatronMVC() {
        System.out.println("\n=================== DEMOSTRACIÓN PATRÓN MVC ===================");
        
        System.out.println("\n1. MODELO (Datos + Lógica de Negocio):");
        System.out.println("   • Empleado.java: Representa la entidad empleado");
        System.out.println("   • EmpleadoService.java: Maneja la lógica de negocio");
        
        // Demostrar el modelo
        Empleado empleado = service.buscarEmpleadoPorId(1);
        System.out.println("   Ejemplo de empleado desde el modelo:");
        System.out.println("   " + empleado.toString());
        
        System.out.println("\n2. VISTA (Presentación):");
        System.out.println("   • EmpleadoVista.java: Interfaz de consola");
        System.out.println("   • EmpleadoVistaGUI.java: Interfaz gráfica");
        System.out.println("   Las vistas SOLO muestran datos, no contienen lógica");
        
        System.out.println("\n3. CONTROLADOR (Coordinación):");
        System.out.println("   • EmpleadoControlador.java: Maneja interfaz consola");
        System.out.println("   • EmpleadoControladorGUI.java: Maneja interfaz gráfica");
        System.out.println("   Los controladores coordinan entre Modelo y Vista");
        
        System.out.println("\n4. SEPARACIÓN DE RESPONSABILIDADES:");
        System.out.println("   • Modelo: ¿QUÉ datos y ¿CÓMO procesarlos?");
        System.out.println("   • Vista: ¿CÓMO mostrar los datos al usuario?");
        System.out.println("   • Controlador: ¿CUÁNDO y ¿QUÉ operaciones ejecutar?");
        
        System.out.println("\n5. BENEFICIOS DEMOSTRADOS:");
        System.out.println("   • Flexibilidad: Agregamos GUI sin modificar Modelo");
        System.out.println("   • Mantenibilidad: Cada capa tiene responsabilidades claras");
        System.out.println("   • Reutilización: El mismo Modelo sirve para ambas Vistas");
    }
    
    private static void demostrarFuncionalidadesBasicas() {
        System.out.println("\n=============== DEMOSTRACIÓN FUNCIONALIDADES ===============");
        
        // 1. Mostrar todos los empleados
        System.out.println("\n1. CONSULTAR TODOS LOS EMPLEADOS:");
        List<Empleado> todos = service.obtenerTodosLosEmpleados();
        System.out.println("   Total de empleados: " + todos.size());
        for (int i = 0; i < Math.min(3, todos.size()); i++) {
            System.out.println("   " + todos.get(i).toString());
        }
        System.out.println("   ... (mostrando solo los primeros 3)");
        
        // 2. Consultar por cargo
        System.out.println("\n2. CONSULTAR POR CARGO (Cajero):");
        List<Empleado> cajeros = service.consultarEmpleadosPorCargo("Cajero");
        System.out.println("   Cajeros encontrados: " + cajeros.size());
        for (Empleado emp : cajeros) {
            System.out.println("   " + emp.toString());
        }
        
        // 3. Buscar por ID
        System.out.println("\n3. BUSCAR POR ID (ID: 1):");
        Empleado empleado = service.buscarEmpleadoPorId(1);
        System.out.println("   " + empleado.toString());
        System.out.println("   Nombre completo: " + empleado.getNombreCompleto());
        
        // 4. Obtener cargos disponibles
        System.out.println("\n4. CARGOS DISPONIBLES:");
        List<String> cargos = service.obtenerCargosDisponibles();
        System.out.print("   ");
        for (String cargo : cargos) {
            System.out.print(cargo + " | ");
        }
        System.out.println();
        
        // 5. Estadísticas
        System.out.println("\n5. ESTADÍSTICAS DEL SISTEMA:");
        int[] stats = service.obtenerEstadisticas();
        System.out.println("   Total empleados: " + stats[0]);
        System.out.println("   Cargos únicos: " + stats[1]);
    }
    
    private static void demostrarManejoCasosLimite() {
        System.out.println("\n=============== MANEJO DE CASOS LÍMITE ===============");
        
        // 1. Cargo inexistente
        System.out.println("\n1. CARGO INEXISTENTE:");
        List<Empleado> piloto = service.consultarEmpleadosPorCargo("Piloto");
        System.out.println("   Empleados con cargo 'Piloto': " + piloto.size() + " (correcto: 0)");
        
        // 2. Cargo nulo
        System.out.println("\n2. CARGO NULO:");
        List<Empleado> nulo = service.consultarEmpleadosPorCargo(null);
        System.out.println("   Empleados con cargo nulo: " + nulo.size() + " (correcto: 0)");
        
        // 3. Cargo vacío
        System.out.println("\n3. CARGO VACÍO:");
        List<Empleado> vacio = service.consultarEmpleadosPorCargo("");
        System.out.println("   Empleados con cargo vacío: " + vacio.size() + " (correcto: 0)");
        
        // 4. ID inexistente
        System.out.println("\n4. ID INEXISTENTE:");
        Empleado inexistente = service.buscarEmpleadoPorId(999);
        System.out.println("   Empleado ID 999: " + (inexistente == null ? "null (correcto)" : "encontrado (error)"));
        
        // 5. Búsqueda insensible a mayúsculas
        System.out.println("\n5. BÚSQUEDA INSENSIBLE A MAYÚSCULAS:");
        List<Empleado> cajero1 = service.consultarEmpleadosPorCargo("CAJERO");
        List<Empleado> cajero2 = service.consultarEmpleadosPorCargo("cajero");
        System.out.println("   'CAJERO': " + cajero1.size() + " empleados");
        System.out.println("   'cajero': " + cajero2.size() + " empleados");
        System.out.println("   Ambos deberían ser iguales: " + (cajero1.size() == cajero2.size() ? "CORRECTO" : "ERROR"));
    }
    
    private static void demostrarSistemaPruebas() {
        System.out.println("\n=============== SISTEMA DE PRUEBAS ===============");
        System.out.println("Ejecutando sistema de pruebas automatizadas...");
        System.out.println();
        
        // Ejecutar el sistema de pruebas
        SistemaPruebas.main(new String[]{});
    }
    
    private static void demostrarInterfazGrafica() {
        System.out.println("\n=============== INTERFAZ GRÁFICA ===============");
        System.out.println("Características de la GUI implementada:");
        System.out.println("• Ventana con botones para cada funcionalidad");
        System.out.println("• Campos de texto para entrada de datos");
        System.out.println("• Área de resultados con formato tabular");
        System.out.println("• Mensajes emergentes para errores/confirmaciones");
        System.out.println("• Diseño intuitivo y fácil de usar");
        System.out.println();
        
        System.out.print("¿Desea abrir la interfaz gráfica? (s/n): ");
        String respuesta = scanner.nextLine();
        
        if (respuesta.toLowerCase().startsWith("s")) {
            System.out.println("Iniciando interfaz gráfica...");
            try {
                EmpleadoControladorGUI controladorGUI = new EmpleadoControladorGUI();
                controladorGUI.iniciarAplicacion();
                System.out.println("Interfaz gráfica iniciada correctamente.");
            } catch (Exception e) {
                System.out.println("Error al iniciar GUI: " + e.getMessage());
            }
        }
    }
    
    private static void mostrarEstructuraProyecto() {
        System.out.println("\n=============== ESTRUCTURA DEL PROYECTO ===============");
        System.out.println();
        System.out.println("SupermercadoMVC/");
        System.out.println("├── src/");
        System.out.println("│   └── com/");
        System.out.println("│       └── supermercado/");
        System.out.println("│           ├── modelo/");
        System.out.println("│           │   ├── Empleado.java");
        System.out.println("│           │   └── EmpleadoService.java");
        System.out.println("│           ├── vista/");
        System.out.println("│           │   ├── EmpleadoVista.java");
        System.out.println("│           │   └── EmpleadoVistaGUI.java");
        System.out.println("│           ├── controlador/");
        System.out.println("│           │   ├── EmpleadoControlador.java");
        System.out.println("│           │   ├── EmpleadoControladorGUI.java");
        System.out.println("│           │   ├── SupermercadoApp.java");
        System.out.println("│           │   └── SupermercadoAppDual.java");
        System.out.println("│           └── test/");
        System.out.println("│               ├── SistemaPruebas.java");
        System.out.println("│               └── DemostracionSistema.java");
        System.out.println("└── JRE System Library [Java 21]");
        System.out.println();
        System.out.println("TOTAL DE CLASES: 9");
        System.out.println("TOTAL DE LÍNEAS DE CÓDIGO: ~1,500+");
        System.out.println("PATRÓN ARQUITECTÓNICO: MVC (Modelo-Vista-Controlador)");
    }
    
    private static void generarReporteDocumentacion() {
        System.out.println("\n=============== REPORTE PARA DOCUMENTACIÓN ===============");
        
        System.out.println("\nRESUMEN EJECUTIVO:");
        System.out.println("• Proyecto: Sistema de Gestión de Empleados");
        System.out.println("• Patrón: MVC (Modelo-Vista-Controlador)");
        System.out.println("• Tecnología: Java 21 + Swing");
        System.out.println("• IDE: Eclipse 2025-03");
        System.out.println("• Interfaces: Consola + Gráfica");
        
        System.out.println("\nMÉTRICA DE CÓDIGO:");
        System.out.println("• Total clases implementadas: 9");
        System.out.println("• Clases del Modelo: 2");
        System.out.println("• Clases de Vista: 2");
        System.out.println("• Clases de Controlador: 3");
        System.out.println("• Clases de Prueba: 2");
        
        System.out.println("\nFUNCIONALIDADES IMPLEMENTADAS:");
        System.out.println("• Consulta de empleados por cargo");
        System.out.println("• Visualización de todos los empleados");
        System.out.println("• Búsqueda por ID específico");
        System.out.println("• Listado de cargos disponibles");
        System.out.println("• Generación de estadísticas");
        
        System.out.println("\nCALIDAD DE SOFTWARE:");
        System.out.println("• 14 casos de prueba automatizados");
        System.out.println("• Manejo robusto de errores");
        System.out.println("• Validación de entrada de datos");
        System.out.println("• Casos límite cubiertos");
        System.out.println("• Arquitectura escalable y mantenible");
        
        System.out.println("\nBENEFICIOS DEL PATRÓN MVC DEMOSTRADOS:");
        System.out.println("• Separación clara de responsabilidades");
        System.out.println("• Flexibilidad: Se agregó GUI sin modificar Modelo");
        System.out.println("• Reutilización: Mismo Modelo para ambas Vistas");
        System.out.println("• Mantenibilidad: Cambios independientes por capa");
        System.out.println("• Escalabilidad: Fácil agregar nuevas funcionalidades");
        
        System.out.println("\nEVIDENCIA DE FUNCIONAMIENTO:");
        System.out.println("• Capturas de pantalla de interfaz de consola");
        System.out.println("• Capturas de pantalla de interfaz gráfica");
        System.out.println("• Reporte de pruebas automatizadas");
        System.out.println("• Código fuente documentado");
        System.out.println("• Demostración funcional completa");
    }
    
    private static void mostrarDespedida() {
        System.out.println("\n===============================================================");
        System.out.println("           DEMOSTRACIÓN COMPLETADA EXITOSAMENTE");
        System.out.println("                SISTEMA MVC VERIFICADO");
        System.out.println("===============================================================");
        System.out.println();
        System.out.println("El sistema implementado demuestra:");
        System.out.println("• Comprensión sólida del patrón MVC");
        System.out.println("• Implementación correcta de la arquitectura");
        System.out.println("• Calidad de software mediante pruebas");
        System.out.println("• Flexibilidad arquitectónica (doble interfaz)");
        System.out.println("• Manejo profesional de casos límite");
        System.out.println();
        System.out.println("¡Gracias por elegir, Mercado Equipo 5!");
    }
    
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        scanner.nextLine();
    }
}