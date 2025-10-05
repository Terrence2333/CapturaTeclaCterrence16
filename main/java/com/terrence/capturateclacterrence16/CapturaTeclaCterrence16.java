/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.terrence.capturateclacterrence16;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
/**
 *
 * @author ASUS
 */
public class CapturaTeclaCterrence16 extends JFrame { 

    private JList<String> listaElementos;
    private DefaultListModel<String> listModel;

    public CapturaTeclaCterrence16() {
        setTitle("Captura de Tecla 'C' - Terrence");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
       
        listModel = new DefaultListModel<>();
        listModel.addElement("Elemento 1: Presiona 'C'");
        listModel.addElement("Elemento 2");
        listModel.addElement("Elemento 3");
        listModel.addElement("Elemento 4");
        listModel.addElement("Elemento 5");
        listModel.addElement("Elemento 6");
        
        listaElementos = new JList<>(listModel);
        listaElementos.setPreferredSize(new Dimension(600, 450));
        
        JScrollPane scrollPane = new JScrollPane(listaElementos);
        
        JButton boton = new JButton("Botón de Ejemplo");
        boton.addActionListener((ActionEvent e) -> {
            System.out.println("El botón ha sido presionado.");
        });
        
        JPanel panelPrincipal = new JPanel(new BorderLayout(30, 30));
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        panelPrincipal.add(boton, BorderLayout.SOUTH);
        
        add(panelPrincipal, BorderLayout.CENTER);

        Action accionTeclaC = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indice = 0;
                
                if (listModel.isEmpty()) {
                    System.out.println("[ACCIÓN 'C'] Lista vacía. No se puede alternar la selección.");
                    return;
                }
                
                if (listaElementos.isSelectedIndex(indice)) {
                    listaElementos.removeSelectionInterval(indice, indice);
                    System.out.println("[ACCIÓN 'C'] Deseleccionado: " + listModel.getElementAt(indice));
                } else {
                    listaElementos.setSelectedIndex(indice);
                    listaElementos.ensureIndexIsVisible(indice);
                    System.out.println("[ACCIÓN 'C'] Seleccionado: " + listModel.getElementAt(indice));
                }
                
                System.out.println("--- ¡Tecla 'C' detectada y acción ejecutada en JList! ---");
            }
        };

        panelPrincipal.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke('c'), 
                "alternarSeleccionC"          
        );
        
        panelPrincipal.getActionMap().put(
                "alternarSeleccionC", 
                accionTeclaC
        );

        pack();
        setLocationRelativeTo(null); 
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CapturaTeclaCterrence16::new);
    }
}

