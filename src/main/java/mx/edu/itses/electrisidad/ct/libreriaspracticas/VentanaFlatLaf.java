/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.libreriaspracticas;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class VentanaFlatLaf {

    public static void main(String[] args) {
        
        // 1. ESTABLECER EL TEMA INICIAL (MODO CLARO)
        // Hacemos esto antes de crear cualquier componente.
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo establecer el Look and Feel.");
        }

        // 2. CREAR LA VENTANA (en el hilo de Swing)
        SwingUtilities.invokeLater(() -> {
            
            JFrame frame = new JFrame("Ejemplo Light/Dark Mode (FlatLaf)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);

            // 3. CREAR LOS BOTONES PARA CAMBIAR EL TEMA
            JButton btnModoClaro = new JButton("Modo Claro");
            JButton btnModoOscuro = new JButton("Modo Oscuro");

            // Acción para el botón de Modo Claro
            btnModoClaro.addActionListener(e -> {
                try {
                    UIManager.setLookAndFeel(new FlatLightLaf());
                    // Actualiza la UI de la ventana y sus componentes
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            // Acción para el botón de Modo Oscuro
            btnModoOscuro.addActionListener(e -> {
                try {
                    UIManager.setLookAndFeel(new FlatDarkLaf());
                    // Actualiza la UI de la ventana y sus componentes
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            // 4. AÑADIR COMPONENTES A LA VENTANA
            JPanel panel = new JPanel();
            panel.add(new JLabel("¡Pulsa un botón!"));
            panel.add(btnModoClaro);
            panel.add(btnModoOscuro);
            
            frame.add(panel);
            frame.setLocationRelativeTo(null); // Centrar
            frame.setVisible(true);
        });
    }
}