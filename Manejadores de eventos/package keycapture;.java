package keycapture;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyCaptureExample extends JFrame {

    private JList<String> lista;
    private DefaultListModel<String> modelo;
    private JButton boton;

    public KeyCaptureExample() {
        setTitle("Captura de tecla C - Ejemplo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultListModel<>();
        modelo.addElement("Elemento 1");
        modelo.addElement("Elemento 2");
        modelo.addElement("Elemento 3");

        lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0);

        boton = new JButton("Presiona 'C' para cambiar el texto del elemento");

        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(boton, BorderLayout.SOUTH);

        lista.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == 'c' || e.getKeyChar() == 'C') {
                    int index = lista.getSelectedIndex();
                    if (index != -1) {
                        String original = modelo.getElementAt(index);
                        modelo.setElementAt(original + " (modificado)", index);
                        System.out.println("Se presionó la tecla C sobre: " + original);
                    } else {
                        System.out.println("No hay ningún elemento seleccionado.");
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KeyCaptureExample ventana = new KeyCaptureExample();
            ventana.setVisible(true);
        });
    }
}
