package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Clase principal de la aplicación
public class ListaTareasApp extends JFrame {
    private DefaultListModel<Tarea> modeloLista; // Modelo para manejar las tareas
    private JList<Tarea> listaTareas;            // Lista visual de tareas
    private JTextField campoTarea;               // Campo de texto para nuevas tareas

    // Constructor: inicializa la interfaz
    public ListaTareasApp() {
        setTitle("Lista de Tareas");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // --- Panel de entrada (Norte) ---
        JPanel panelEntrada = new JPanel(new BorderLayout());
        campoTarea = new JTextField();
        JButton botonAgregar = new JButton("Añadir Tarea");
        panelEntrada.add(campoTarea, BorderLayout.CENTER);
        panelEntrada.add(botonAgregar, BorderLayout.EAST);

        // --- Lista de tareas (Centro) ---
        modeloLista = new DefaultListModel<>();
        listaTareas = new JList<>(modeloLista);
        listaTareas.setCellRenderer(new TareaRenderer()); // Renderer personalizado
        JScrollPane scroll = new JScrollPane(listaTareas);

        // --- Panel de botones (Sur) ---
        JPanel panelBotones = new JPanel();
        JButton botonCompletar = new JButton("Marcar como Completada");
        JButton botonEliminar = new JButton("Eliminar Tarea");
        panelBotones.add(botonCompletar);
        panelBotones.add(botonEliminar);

        // Añadir paneles al panel principal
        panelPrincipal.add(panelEntrada, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        // -------------------------------
        // MANEJO DE EVENTOS
        // -------------------------------

        // Evento botón Añadir
        botonAgregar.addActionListener(e -> agregarTarea());

        // Evento presionar Enter en el campo de texto
        campoTarea.addActionListener(e -> agregarTarea());

        // Evento botón Completar
        botonCompletar.addActionListener(e -> marcarComoCompletada());

        // Evento botón Eliminar
        botonEliminar.addActionListener(e -> eliminarTarea());

        // Evento doble clic en una tarea para marcar como completada
        listaTareas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // doble clic
                    marcarComoCompletada();
                }
            }
        });
    }

    // Método para añadir una tarea
    private void agregarTarea() {
        String texto = campoTarea.getText().trim();
        if (!texto.isEmpty()) {
            modeloLista.addElement(new Tarea(texto));
            campoTarea.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Escribe una tarea antes de añadirla.");
        }
    }

    // Método para marcar como completada
    private void marcarComoCompletada() {
        int index = listaTareas.getSelectedIndex();
        if (index != -1) {
            Tarea tarea = modeloLista.getElementAt(index);
            tarea.setCompletada(!tarea.isCompletada()); // Cambia el estado
            listaTareas.repaint(); // Refresca la lista
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea para marcarla.");
        }
    }

    // Método para eliminar una tarea
    private void eliminarTarea() {
        int index = listaTareas.getSelectedIndex();
        if (index != -1) {
            modeloLista.remove(index);
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea para eliminarla.");
        }
    }

    // Método main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ListaTareasApp().setVisible(true);
        });
    }
}

// -------------------------------------
// Clase Tarea: representa cada tarea
// -------------------------------------
class Tarea {
    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}

// -------------------------------------
// Renderer para mostrar tareas tachadas
// -------------------------------------
class TareaRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                  boolean isSelected, boolean cellHasFocus) {
        Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

        if (c instanceof JLabel && value instanceof Tarea) {
            Tarea tarea = (Tarea) value;
            JLabel label = (JLabel) c;

            if (tarea.isCompletada()) {
                label.setText("<html><strike>" + tarea.getDescripcion() + "</strike></html>");
                label.setForeground(Color.GRAY);
            } else {
                label.setText(tarea.getDescripcion());
                label.setForeground(Color.BLACK);
            }
        }
        return c;
    }
}
