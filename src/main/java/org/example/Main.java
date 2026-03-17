package org.example;

import com.formdev.flatlaf.FlatDarkLaf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.gui.MainFrame;
import org.example.jdbc.ReleaseDAO;
import org.example.model.Release;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    private static final Logger log = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        showFrame();

        /**Release releaseTest = new Release(
                0,
                "Canción de prueba",
                LocalDate.now(),
                "Trap",
                "ES1234567890",
                "C:/portadas/test.jpg",
                3.45,
                new BigDecimal("15.50")
        );

        try {
            ReleaseDAO dao = new ReleaseDAO();
            dao.save(releaseTest);
            System.out.println("Llamada al DAO completada");
        } catch (Exception e) {
            e.printStackTrace(); // Esto te dirá el error real si el log falla
        }*/
    }

    public static void showFrame() {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
