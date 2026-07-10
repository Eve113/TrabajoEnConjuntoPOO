package com.unal.poo.Actividad5_EPR_JGH;

import javax.swing.SwingUtilities;

public class Main {
    
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new VistaCRUD().setVisible(true);

        });

    }   
}
