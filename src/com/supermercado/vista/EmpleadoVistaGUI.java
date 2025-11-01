package com.supermercado.vista;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import java.awt.event.ActionListener;
import com.supermercado.modelo.Empleado;

/**
 * Clase Vista GUI - Solo Swing, sin AWT
 * Interfaz gráfica básica pero completamente funcional
 */
public class EmpleadoVistaGUI extends JFrame {
    
    // Componentes de entrada
    private JTextField txtCargo;
    private JTextField txtId;
    
    // Área de resultados
    private JTextArea txtResultados;
    private JScrollPane scrollResultados;
    
    // Botones
    private JButton btnConsultarCargo;
    private JButton btnVerTodos;
    private JButton btnBuscarId;
    private JButton btnLimpiar;
    private JButton btnEstadisticas;
    private JButton btnCargos;
    
    public EmpleadoVistaGUI() {
        configurarVentana();
        crearComponentes();
        organizarLayout();
    }
    
    private void configurarVentana() {
        setTitle("Sistema de Empleados - Supermercado Equipo 5");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
    }
    
    private void crearComponentes() {
        // Campos de entrada
        txtCargo = new JTextField(15);
        txtId = new JTextField(10);
        
        // Área de resultados
        txtResultados = new JTextArea(25, 60);
        txtResultados.setEditable(false);
        scrollResultados = new JScrollPane(txtResultados);
        
        // Botones
        btnConsultarCargo = new JButton("Consultar por Cargo");
        btnVerTodos = new JButton("Ver Todos los Empleados");
        btnBuscarId = new JButton("Buscar por ID");
        btnLimpiar = new JButton("Limpiar Resultados");
        btnEstadisticas = new JButton("Ver Estadísticas");
        btnCargos = new JButton("Ver Cargos Disponibles");
    }
    
    private void organizarLayout() {
        // Panel principal con diseño vertical
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        
        // Panel de entrada
        JPanel panelEntrada = new JPanel();
        panelEntrada.add(new JLabel("Cargo:"));
        panelEntrada.add(txtCargo);
        panelEntrada.add(new JLabel("   ID:"));
        panelEntrada.add(txtId);
        
        // Panel de botones - primera fila
        JPanel panelBotones1 = new JPanel();
        panelBotones1.add(btnConsultarCargo);
        panelBotones1.add(btnVerTodos);
        panelBotones1.add(btnBuscarId);
        
        // Panel de botones - segunda fila
        JPanel panelBotones2 = new JPanel();
        panelBotones2.add(btnCargos);
        panelBotones2.add(btnEstadisticas);
        panelBotones2.add(btnLimpiar);
        
        // Agregar todo al panel principal
        panelPrincipal.add(panelEntrada);
        panelPrincipal.add(panelBotones1);
        panelPrincipal.add(panelBotones2);
        panelPrincipal.add(scrollResultados);
        
        // Agregar al frame
        add(panelPrincipal);
    }
    
    // Métodos para mostrar datos
    public void mostrarEmpleados(List<Empleado> empleados, String titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(70)).append("\n");
        sb.append("  ").append(titulo.toUpperCase()).append("\n");
        sb.append("=".repeat(70)).append("\n\n");
        
        if (empleados.isEmpty()) {
            sb.append("No se encontraron empleados con los criterios especificados.\n");
        } else {
            // Encabezados
            sb.append(String.format("%-5s %-15s %-15s %-12s %-15s %s\n",
                "ID", "NOMBRE", "APELLIDO", "CARGO", "DEPARTAMENTO", "SALARIO"));
            sb.append("-".repeat(70)).append("\n");
            
            // Datos
            for (Empleado emp : empleados) {
                sb.append(String.format("%-5d %-15s %-15s %-12s %-15s $%.0f\n",
                    emp.getId(),
                    emp.getNombre(),
                    emp.getApellido(),
                    emp.getCargo(),
                    emp.getDepartamento(),
                    emp.getSalario()));
            }
            
            sb.append("\n").append("=".repeat(70)).append("\n");
            sb.append("Total de empleados encontrados: ").append(empleados.size()).append("\n");
        }
        
        txtResultados.setText(sb.toString());
        txtResultados.setCaretPosition(0);
    }
    
    public void mostrarEmpleadoDetalle(Empleado empleado) {
        StringBuilder sb = new StringBuilder();
        
        if (empleado == null) {
            sb.append("=".repeat(50)).append("\n");
            sb.append("  EMPLEADO NO ENCONTRADO\n");
            sb.append("=".repeat(50)).append("\n");
            sb.append("No se encontró un empleado con ese ID.\n");
        } else {
            sb.append("=".repeat(50)).append("\n");
            sb.append("  DETALLE DEL EMPLEADO\n");
            sb.append("=".repeat(50)).append("\n");
            sb.append("ID: ").append(empleado.getId()).append("\n");
            sb.append("Nombre completo: ").append(empleado.getNombreCompleto()).append("\n");
            sb.append("Cargo: ").append(empleado.getCargo()).append("\n");
            sb.append("Departamento: ").append(empleado.getDepartamento()).append("\n");
            sb.append("Salario: $").append(String.format("%.0f", empleado.getSalario())).append("\n");
            sb.append("=".repeat(50)).append("\n");
        }
        
        txtResultados.setText(sb.toString());
    }
    
    public void mostrarCargosDisponibles(List<String> cargos) {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(40)).append("\n");
        sb.append("  CARGOS DISPONIBLES\n");
        sb.append("=".repeat(40)).append("\n");
        
        for (int i = 0; i < cargos.size(); i++) {
            sb.append((i + 1)).append(". ").append(cargos.get(i)).append("\n");
        }
        
        sb.append("\n").append("=".repeat(40)).append("\n");
        sb.append("Total de cargos: ").append(cargos.size()).append("\n");
        sb.append("=".repeat(40)).append("\n");
        
        txtResultados.setText(sb.toString());
    }
    
    public void mostrarEstadisticas(int[] stats) {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(40)).append("\n");
        sb.append("  ESTADÍSTICAS GENERALES\n");
        sb.append("=".repeat(40)).append("\n");
        sb.append("Total de empleados: ").append(stats[0]).append("\n");
        sb.append("Total de cargos únicos: ").append(stats[1]).append("\n");
        sb.append("Departamentos activos: Múltiples\n");
        sb.append("Sistema: Operativo\n");
        sb.append("=".repeat(40)).append("\n");
        
        txtResultados.setText(sb.toString());
    }
    
    // Métodos para obtener datos
    public String obtenerCargo() {
        return txtCargo.getText().trim();
    }
    
    public String obtenerIdTexto() {
        return txtId.getText().trim();
    }
    
    // Métodos para configurar eventos
    public void setConsultarPorCargoListener(ActionListener listener) {
        btnConsultarCargo.addActionListener(listener);
    }
    
    public void setVerTodosListener(ActionListener listener) {
        btnVerTodos.addActionListener(listener);
    }
    
    public void setBuscarPorIdListener(ActionListener listener) {
        btnBuscarId.addActionListener(listener);
    }
    
    public void setLimpiarListener(ActionListener listener) {
        btnLimpiar.addActionListener(listener);
    }
    
    public void setEstadisticasListener(ActionListener listener) {
        btnEstadisticas.addActionListener(listener);
    }
    
    public void setVerCargosListener(ActionListener listener) {
        btnCargos.addActionListener(listener);
    }
    
    // Métodos auxiliares
    public void limpiarResultados() {
        txtCargo.setText("");
        txtId.setText("");
        txtResultados.setText("Seleccione una opción para ver los resultados.");
    }
    
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void mostrar() {
        setVisible(true);
    }
}