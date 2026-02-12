/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversor.de.base.pkg1.pkg16;

import java.util.Scanner;

/**
 *
 * @author SigkillDan01
 */
public class ConversorDeBase116 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in);
    System.out.print("➤➤ ¿Cuál es el número que desea convertir? ");
    String numero = sc.next();
    System.out.print("➤➤ ¿Cuál es la base original del número (1-16)? ");
    int base = sc.nextInt();
    System.out.print("➤➤ ¿Cuál es la base a la que desea convertir? ");
    int nueva_base = sc.nextInt();
    System.out.println("");
    System.out.println(
            "➤➤ La conversión del número " + numero +
            "\n" + "    en la base " + base +
            "\n" + "    es " + convertidor_de_base(numero, base, nueva_base) +
            "\n" + "    en la base " + nueva_base);
    }
    public static String convertidor_de_base(String numero, int base, int nueva_base) {
    int valor_numerico = 0;
    for (int i = 0; i < numero.length(); i++) {
      int valor_posicional;
        switch (numero.charAt(i)) {
            case 'A', 'a' -> valor_posicional = 10;
            case 'B', 'b' -> valor_posicional = 11;
            case 'C', 'c' -> valor_posicional = 12;
            case 'D', 'd' -> valor_posicional = 13;
            case 'E', 'e' -> {
                valor_posicional = 14;
                System.out.println(valor_posicional);
            }
            case 'F', 'f' -> valor_posicional = 15;
            default -> valor_posicional = (int) numero.charAt(i) - '0';
        }
      valor_numerico += valor_posicional * Math.pow(base, numero.length() - 1 - i);
    }
    String nuevo_numero = "";
    while (valor_numerico > 0) {
      char nuevo_caracter;
      nuevo_caracter = (char) (switch (valor_numerico % nueva_base) {
            case 10 -> 'A';
            case 11 -> 'B';
            case 12 -> 'C';
            case 13 -> 'D';
            case 14 -> 'E';
            case 15 -> 'F';
            default -> (valor_numerico % nueva_base) + '0';
        });
      nuevo_numero = nuevo_caracter + nuevo_numero;
      valor_numerico /= nueva_base;
    }
    return nuevo_numero;
  }
}
