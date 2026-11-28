package bab6;

import javax.swing.JOptionPane;

public class Bab6 {

    public static void main(String[] args) {

        // Input angka
        String temp = JOptionPane.showInputDialog(
            null,
            "Masukan Angka",
            "Menentukan Ganjil Genap",
            JOptionPane.QUESTION_MESSAGE
        );

        int input = Integer.parseInt(temp);
        System.out.println(input % 2);

        // Cek ganjil/genap
        if ((input % 2) == 0) {
            JOptionPane.showMessageDialog(
                null,
                "Angka : " + input + " adalah bilangan GENAP",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                "Angka : " + input + " adalah bilangan GANJIL",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );

            // Input umur
            String umur = JOptionPane.showInputDialog(null, "Kamu umur berapa?");
            int umurInt = Integer.parseInt(umur);

            if (umurInt <= 5) {
                JOptionPane.showMessageDialog(null, "Balita");
            } else if (umurInt >= 6 && umurInt <= 11) {
                JOptionPane.showMessageDialog(null, "Anak-anak");
            } else if (umurInt >= 12 && umurInt <= 25) {
                JOptionPane.showMessageDialog(null, "Remaja");
            } else {
                JOptionPane.showMessageDialog(null, "Dewasa");
            }

            // Input nilai
            String nilai = JOptionPane.showInputDialog(null, "Masukan nilai :");

            switch (nilai.toUpperCase()) {
                case "A":
                    JOptionPane.showMessageDialog(null, "Sangat baik.");
                    break;
                case "B":
                    JOptionPane.showMessageDialog(null, "Baik.");
                    break;
                case "C":
                    JOptionPane.showMessageDialog(null, "Cukup.");
                    break;
                case "D":
                    JOptionPane.showMessageDialog(null, "Jelek.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Salah memasukan nilai!");
                    break;
            }
        }
    }
}
