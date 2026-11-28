package bab7;

import javax.swing.JOptionPane;

public class Bab7 {

    public static void main(String[] args) {

         String nama[] = new String[3];
         nama[0] = "Apit";
         nama[1] = "Caca";
         nama[2] = "Capit";

         System.out.println("Index 0 : " + nama[0]);
         System.out.println("Index 1 : " + nama[1]);
         System.out.println("Index 2 : " + nama[2]);

         nama[0] = JOptionPane.showInputDialog(null, "Nama :", "index ke-0", JOptionPane.INFORMATION_MESSAGE);
         nama[1] = JOptionPane.showInputDialog(null, "Nama :", "index ke-1", JOptionPane.INFORMATION_MESSAGE);
         nama[2] = JOptionPane.showInputDialog(null, "Nama :", "index ke-2", JOptionPane.INFORMATION_MESSAGE);

         JOptionPane.showMessageDialog(null, nama[0] + ", " + nama[1] + "," + nama[2]);

         String umur[][] = new String[2][2];
         umur[0][0] = "Apit";
         umur[0][1] = "16";
         umur[1][0] = "Caca";
         umur[1][1] = "16";

         System.out.println("Nama : " + umur[0][0] + " umur : " + umur[0][1]);
         System.out.println("Nama : " + umur[1][0] + " umur : " + umur[1][1]);
    }

}
