/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prueba22;

/**
 *
 * @author B17-1-0207-008
 */
import javax.swing.JOptionPane;

public class Prueba22 {

    public static void main(String[] args) {
        // Definición de variables
        int a, b, c, d, e;
        boolean condition;

        // Entrada de datos con JOptionPane
        a = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un número entero a:"));
        b = Integer.parseInt(JOptionPane.showInputDialog(null, "Bien, ahora un entero b:"));
        c = Integer.parseInt(JOptionPane.showInputDialog(null, "También ingrese un entero c:"));
        d = Integer.parseInt(JOptionPane.showInputDialog(null, "Después, inserte un valor entero d:"));
        e = Integer.parseInt(JOptionPane.showInputDialog(null, "Luego, un valor entero e:"));
        condition = Boolean.parseBoolean(JOptionPane.showInputDialog(null, "Por último, ingrese un valor booleano (true/false):"));

        // Construcción del mensaje de salida
        StringBuilder mensaje = new StringBuilder();

        mensaje.append("Valor inicial de a = ").append(a).append("\n\n");

        // Operador de pre-incremento (++a)
        c = ++a;
        mensaje.append("1️. Preincremento (++a):\n")
               .append("Nuevo valor de a = ").append(a)
               .append("\nValor de c = ").append(c).append("\n\n");

        // Operador de post-incremento (b++)
        c = b++ * ++a;
        mensaje.append("2️. Postincremento (b++):\n")
               .append("Nuevo valor de b = ").append(b)
               .append("Valor de a = ").append(a)
               .append("\nValor de c = ").append(c).append("\n\n");

        // Operador de pre-decremento (--d)
        c = --d - ++e;
        mensaje.append("3️. Predecremento (--d):\n")
               .append("Nuevo valor de d = ").append(d)
               .append("Valor de e = ").append(e)
               .append("\nValor de c = ").append(c).append("\n\n");

        // Operador de post-decremento (e--)
        c = e-- / ++a;
        mensaje.append("4️. Postdecremento (e--):\n")
               .append("Nuevo valor de e = ").append(e)
               .append("Valor de a = ").append(a)
               .append("\nValor de c = ").append(c).append("\n\n");

        // Operador lógico NOT
        mensaje.append("5️. Operador lógico NOT:\n")
               .append("Valor de condition = ").append(condition)
               .append("\nValor de !condition = ").append(!condition).append("\n");

        // Mostrar todo en una ventana final
        JOptionPane.showMessageDialog(null, mensaje.toString(), "Resultados de la Prueba", JOptionPane.INFORMATION_MESSAGE);
    }
}