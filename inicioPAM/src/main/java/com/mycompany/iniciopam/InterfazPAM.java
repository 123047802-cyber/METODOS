/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iniciopam;



/**
 *
 * @author reyes
 */
import javax.swing.*;
public class InterfazPAM {

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Inicio PAM");
        ventana.setSize(400, 300);

        JButton btnReglamento = new JButton("Reglamento");
        btnReglamento.addActionListener(e -> areaTexto.setText(pam.ReglamentoPOO()));
        ventana.add(btnReglamento);
        JButton btnLineamientos = new JButton("Lineamientos");
        btnLineamientos.addActionListener(e -> areaTexto.setText(pam.LineamientosClassroom()));
        ventana.add(btnLineamientos);
        JButton btnFechas = new JButton("Fechas");
        btnFechas.addActionListener(e -> areaTexto.setText(pam.FechasDeParciales()));
        ventana.add(btnFechas);
        JButton btnPorcentajes = new JButton("Porcentajes");
        btnPorcentajes.addActionListener(e -> areaTexto.setText(pam.PorcentajesPorParcial()));
        ventana.add(btnPorcentajes);

        ventana.setVisible(true);
    }
}