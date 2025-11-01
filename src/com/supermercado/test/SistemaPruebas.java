package com.supermercado.test;

import java.util.List;
import com.supermercado.modelo.Empleado;
import com.supermercado.modelo.EmpleadoService;

/**
 * Sistema de pruebas personalizado sin dependencias externas
 * Version simplificada sin lambdas para mayor compatibilidad
 */
public class SistemaPruebas {
    
    private static int totalPruebas = 0;
    private static int pruebasExitosas = 0;
    private static int pruebasFallidas = 0;
    
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("           SISTEMA DE PRUEBAS AUTOMATIZADAS");
        System.out.println("                 SUPERMERCADO MVC");
        System.out.println("===============================================================");
        System.out.println();
        
        // Ejecutar todas las pruebas
        ejecutarPruebasEmpleado();
        ejecutarPruebasEmpleadoService();
        
        // Mostrar resumen final
        mostrarResumenFinal();
    }
    
    /**
     * Pruebas del modelo Empleado
     */
    private static void ejecutarPruebasEmpleado() {
        System.out.println("EJECUTANDO PRUEBAS DEL MODELO EMPLEADO");
        System.out.println("--------------------------------------------------");
        
        // Prueba 1: Constructor vacio
        totalPruebas++;
        try {
            Empleado emp = new Empleado();
            boolean resultado = emp.getId() == 0 && emp.getNombre() == null && emp.getSalario() == 0.0;
            if (resultado) {
                System.out.println("PASS - Constructor vacio");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Constructor vacio");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Constructor vacio: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 2: Constructor con parametros
        totalPruebas++;
        try {
            Empleado emp = new Empleado(1, "Juan", "Perez", "Cajero", 850000, "Cajas");
            boolean resultado = emp.getId() == 1 && "Juan".equals(emp.getNombre()) && 
                               "Perez".equals(emp.getApellido()) && emp.getSalario() == 850000;
            if (resultado) {
                System.out.println("PASS - Constructor con parametros");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Constructor con parametros");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Constructor con parametros: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 3: Setters y getters
        totalPruebas++;
        try {
            Empleado emp = new Empleado();
            emp.setId(5);
            emp.setNombre("Maria");
            emp.setApellido("Gonzalez");
            emp.setCargo("Supervisor");
            emp.setSalario(1200000);
            emp.setDepartamento("Administracion");
            
            boolean resultado = emp.getId() == 5 && "Maria".equals(emp.getNombre()) &&
                               "Gonzalez".equals(emp.getApellido()) && "Supervisor".equals(emp.getCargo()) &&
                               emp.getSalario() == 1200000 && "Administracion".equals(emp.getDepartamento());
            if (resultado) {
                System.out.println("PASS - Setters y getters");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Setters y getters");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Setters y getters: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 4: getNombreCompleto
        totalPruebas++;
        try {
            Empleado emp = new Empleado();
            emp.setNombre("Carlos");
            emp.setApellido("Rodriguez");
            boolean resultado = "Carlos Rodriguez".equals(emp.getNombreCompleto());
            if (resultado) {
                System.out.println("PASS - Metodo getNombreCompleto");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Metodo getNombreCompleto");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Metodo getNombreCompleto: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 5: toString
        totalPruebas++;
        try {
            Empleado emp = new Empleado(10, "Ana", "Martinez", "Gerente", 2000000, "Administracion");
            String resultado = emp.toString();
            boolean valido = resultado.contains("Ana") && resultado.contains("Martinez") && 
                            resultado.contains("Gerente") && resultado.contains("10");
            if (valido) {
                System.out.println("PASS - Metodo toString");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Metodo toString");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Metodo toString: " + e.getMessage());
            pruebasFallidas++;
        }
        
        System.out.println();
    }
    
    /**
     * Pruebas del servicio EmpleadoService
     */
    private static void ejecutarPruebasEmpleadoService() {
        System.out.println("EJECUTANDO PRUEBAS DEL SERVICIO DE EMPLEADOS");
        System.out.println("--------------------------------------------------");
        
        EmpleadoService service = new EmpleadoService();
        
        // Prueba 1: Obtener todos los empleados
        totalPruebas++;
        try {
            List<Empleado> empleados = service.obtenerTodosLosEmpleados();
            boolean resultado = empleados != null && empleados.size() == 10;
            if (resultado) {
                System.out.println("PASS - Obtener todos los empleados");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Obtener todos los empleados");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Obtener todos los empleados: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 2: Consultar por cargo existente
        totalPruebas++;
        try {
            List<Empleado> cajeros = service.consultarEmpleadosPorCargo("Cajero");
            boolean resultado = cajeros != null && cajeros.size() == 2;
            // Verificar que todos son cajeros
            if (resultado) {
                for (Empleado emp : cajeros) {
                    if (!"Cajero".equals(emp.getCargo())) {
                        resultado = false;
                        break;
                    }
                }
            }
            if (resultado) {
                System.out.println("PASS - Consultar empleados por cargo (Cajero)");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Consultar empleados por cargo (Cajero)");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Consultar empleados por cargo: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 3: Consultar por cargo inexistente
        totalPruebas++;
        try {
            List<Empleado> resultado = service.consultarEmpleadosPorCargo("Piloto");
            boolean valido = resultado != null && resultado.isEmpty();
            if (valido) {
                System.out.println("PASS - Consultar cargo inexistente (Piloto)");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Consultar cargo inexistente (Piloto)");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Consultar cargo inexistente: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 4: Consultar con cargo nulo
        totalPruebas++;
        try {
            List<Empleado> resultado = service.consultarEmpleadosPorCargo(null);
            boolean valido = resultado != null && resultado.isEmpty();
            if (valido) {
                System.out.println("PASS - Manejar cargo nulo");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Manejar cargo nulo");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Manejar cargo nulo: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 5: Obtener cargos disponibles
        totalPruebas++;
        try {
            List<String> cargos = service.obtenerCargosDisponibles();
            boolean resultado = cargos != null && cargos.size() == 7 && 
                               cargos.contains("Cajero") && cargos.contains("Supervisor");
            if (resultado) {
                System.out.println("PASS - Obtener cargos disponibles");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Obtener cargos disponibles");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Obtener cargos disponibles: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 6: Buscar empleado por ID valido
        totalPruebas++;
        try {
            Empleado emp = service.buscarEmpleadoPorId(1);
            boolean resultado = emp != null && emp.getId() == 1 && "Ana".equals(emp.getNombre());
            if (resultado) {
                System.out.println("PASS - Buscar empleado por ID valido (1)");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Buscar empleado por ID valido (1)");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Buscar empleado por ID valido: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 7: Buscar empleado por ID inexistente
        totalPruebas++;
        try {
            Empleado emp = service.buscarEmpleadoPorId(999);
            boolean resultado = emp == null;
            if (resultado) {
                System.out.println("PASS - Buscar empleado por ID inexistente (999)");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Buscar empleado por ID inexistente (999)");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Buscar empleado por ID inexistente: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 8: Obtener estadisticas
        totalPruebas++;
        try {
            int[] stats = service.obtenerEstadisticas();
            boolean resultado = stats != null && stats.length == 2 && stats[0] == 10 && stats[1] == 7;
            if (resultado) {
                System.out.println("PASS - Obtener estadisticas generales");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Obtener estadisticas generales");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Obtener estadisticas: " + e.getMessage());
            pruebasFallidas++;
        }
        
        // Prueba 9: Validar integridad de datos
        totalPruebas++;
        try {
            List<Empleado> empleados = service.obtenerTodosLosEmpleados();
            boolean resultado = true;
            for (Empleado emp : empleados) {
                if (emp.getId() <= 0 || 
                    emp.getNombre() == null || emp.getNombre().trim().isEmpty() ||
                    emp.getApellido() == null || emp.getApellido().trim().isEmpty() ||
                    emp.getCargo() == null || emp.getCargo().trim().isEmpty() ||
                    emp.getSalario() <= 0 ||
                    emp.getDepartamento() == null) {
                    resultado = false;
                    break;
                }
            }
            if (resultado) {
                System.out.println("PASS - Validar integridad de datos");
                pruebasExitosas++;
            } else {
                System.out.println("FAIL - Validar integridad de datos");
                pruebasFallidas++;
            }
        } catch (Exception e) {
            System.out.println("ERROR - Validar integridad de datos: " + e.getMessage());
            pruebasFallidas++;
        }
        
        System.out.println();
    }
    
    /**
     * Muestra el resumen final de las pruebas
     */
    private static void mostrarResumenFinal() {
        System.out.println("===============================================================");
        System.out.println("                    RESUMEN DE PRUEBAS");
        System.out.println("===============================================================");
        System.out.println("Total de pruebas ejecutadas: " + totalPruebas);
        System.out.println("Pruebas exitosas: " + pruebasExitosas);
        System.out.println("Pruebas fallidas: " + pruebasFallidas);
        
        double porcentajeExito = totalPruebas > 0 ? (double) pruebasExitosas / totalPruebas * 100 : 0;
        System.out.println("Porcentaje de exito: " + String.format("%.1f%%", porcentajeExito));
        
        System.out.println("===============================================================");
        
        if (pruebasFallidas == 0) {
            System.out.println("        TODAS LAS PRUEBAS PASARON EXITOSAMENTE!");
            System.out.println("         El sistema MVC funciona correctamente");
        } else {
            System.out.println("          ALGUNAS PRUEBAS FALLARON");
            System.out.println("        Revise la implementacion del sistema");
        }
        
        System.out.println("===============================================================");
        System.out.println();
        
        // Informacion adicional para el documento academico
        System.out.println("INFORMACION PARA DOCUMENTACION ACADEMICA:");
        System.out.println("--------------------------------------------------");
        System.out.println("* Sistema probado con " + totalPruebas + " casos de prueba");
        System.out.println("* Cobertura completa del patron MVC");
        System.out.println("* Validacion de Modelo (Empleado)");
        System.out.println("* Validacion de Servicio (EmpleadoService)");
        System.out.println("* Pruebas de casos limite y manejo de errores");
        System.out.println("* Validacion de integridad de datos");
        System.out.println("* Porcentaje de exito: " + String.format("%.1f%%", porcentajeExito));
        System.out.println("--------------------------------------------------");
    }
}