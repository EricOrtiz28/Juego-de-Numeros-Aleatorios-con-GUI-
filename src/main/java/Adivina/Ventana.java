package Adivina;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class Ventana extends JFrame{
    private JButton boton;
    private JPanel panel;
    private ImageIcon star;
    private JTextField cajaTexto;
    private JLabel etiqueta;
    private JLabel etiqueta1;
    private int n;
    public Ventana(){
     setSize(500,500);
     setLocationRelativeTo(null);
     iniciarComponentes();
     setDefaultCloseOperation(EXIT_ON_CLOSE);
     setTitle("Juego Números Aleatorios");
 }
    private void iniciarComponentes(){
        iniciarPanel();
        iniciarBoton();
        iniciarEtiquetas();
        iniciarCaja();
    }
     private void iniciarPanel(){
         panel = new JPanel();
         panel.setBackground(Color.cyan);
         panel.setLayout(null);
         getContentPane().add(panel);
     }
    private void iniciarBoton(){
        boton = new JButton();
        boton.setBounds(300, 50, 90, 45);
        star=new ImageIcon("star.jpg");
        boton.setIcon(new ImageIcon(star.getImage().getScaledInstance(boton.getWidth(),boton.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(boton);
        eventoOyenteDeAccion();
    }
    private void iniciarCaja(){
        cajaTexto = new JTextField();
        cajaTexto.setBounds(10, 50, 200, 30);
        cajaTexto.setForeground(Color.BLACK);
        cajaTexto.setBackground(Color.yellow);
        cajaTexto.setFont(new Font("Times New Roman",3,14));
        cajaTexto.setEnabled(false);
        panel.add(cajaTexto);
        eventoOyenteDeAccion1();
    }
    private void iniciarEtiquetas(){
        etiqueta = new JLabel();
        etiqueta.setText("Digite un numero");
        etiqueta.setBounds(10, 22, 200, 30);
        etiqueta.setFont(new Font("Times New Roman",3,20));
        panel.add(etiqueta);
        etiqueta1 = new JLabel();
        etiqueta1.setBounds(10, 100, 300, 30);
        etiqueta1.setFont(new Font("Times New Roman",3,20));
        panel.add(etiqueta1);
    }
     private void eventoOyenteDeAccion1(){
     ActionListener oyenteDeAccion = new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
             if(!cajaTexto.getText().trim().isEmpty()) {
    try {        
        if(Integer.parseInt(cajaTexto.getText())==n){
                     etiqueta1.setText("Ganaste");
                     cajaTexto.setText("");
                     boton.setEnabled(true);
                     cajaTexto.setEnabled(false);
                 }
                 else if(Integer.parseInt(cajaTexto.getText())>n){
                     etiqueta1.setText("El número es menor a "+cajaTexto.getText());  
                     cajaTexto.setText("");
                 }
                 else{
                     etiqueta1.setText("El número es mayor a "+cajaTexto.getText());
                     cajaTexto.setText("");
                 }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Introduce un número válido.",
                "Error de Entrada", JOptionPane.PLAIN_MESSAGE,
                new ImageIcon(new File("error.png").getAbsolutePath()));
        cajaTexto.setText("");
        }
      }
    }
   };
     cajaTexto.addActionListener(oyenteDeAccion);
 }
    private void eventoOyenteDeAccion(){
     ActionListener oyenteDeAccion = new ActionListener(){
         @Override
         public void actionPerformed(ActionEvent e) {
             cajaTexto.setEnabled(true);
             boton.setEnabled(false);
             etiqueta1.setText("");
             Random random = new Random();
             n = random.nextInt(100);
             
         }
     };
     boton.addActionListener(oyenteDeAccion);
 }
}