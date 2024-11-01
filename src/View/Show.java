package View;

import javax.swing.JOptionPane;

import Controller.Controller;

import java.util.ArrayList;
import Model.classes.*;

public class Show {
    public static void showMenu(ArrayList<User> user) {
        int pilihan = -1;
        
        do {
            String input = JOptionPane.showInputDialog(null,
                "Menu:\n" +
                "1. Print Search User Data\n" +
                "2. Print NA By NIM\n" +
                "3. Print Nilai Rata MK\n" +
                "4. Print Tidak Lulus\n" +
                "5. Print Matkul Diambil Mhs\n" +
                "6. Print Jam Mengajar Dosen\n" +
                "7. Print Gaji\n" +
                "0. Keluar\n" +
                "Pilih menu:", "Menu Utama", JOptionPane.INFORMATION_MESSAGE);

            if (input == null) {  
                pilihan = 0;
                break;
            }

            // Pengecekan apakah input adalah angka
            if (input.matches("\\d+")) {
                pilihan = Integer.parseInt(input);
            } else {
                JOptionPane.showMessageDialog(null, "Input tidak valid. Masukkan angka.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    printUser(user);
                    break;
                case 2:
                    printNilaiAkhir(user);
                    break;
                case 3:
                    printNilaiRataMK(user);
                    break;
                case 4:
                    printTidakLulus(user);
                    break;
                case 5:
                    printMatkulAmbil(user);
                    break;
                case 6:
                    printJamDosen(user);
                    break;
                case 7:
                    printGaji(user);
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Keluar dari program.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Pilihan tidak valid. Coba lagi.");
                    break;
            }
        } while (pilihan != 0);
    }

    public static void printUser(ArrayList<User> user) {
        String nama = JOptionPane.showInputDialog("Masukkan nama: ");
        User name = Controller.getUser(nama, user);
        JOptionPane.showMessageDialog(null, name.toString());
    }

    public static void printNilaiAkhir(ArrayList<User> user) {
        String NIM = JOptionPane.showInputDialog("Masukkan NIM: ");
        String KodeMK = JOptionPane.showInputDialog("Masukkan Kode MK: ");
        Double na = Controller.getNilaiAkhir(NIM, KodeMK, user);
        JOptionPane.showMessageDialog(null, na);
    }

    public static void printNilaiRataMK(ArrayList<User> user) {
        String KodeMK = JOptionPane.showInputDialog("Masukkan Kode MK: ");
        Double na = Controller.getNAMatkul(KodeMK, user);
        JOptionPane.showMessageDialog(null, na);
    }

    public static void printTidakLulus(ArrayList<User> user) {
        String KodeMK = JOptionPane.showInputDialog("Masukkan Kode MK: ");
        int[] tidakLulus = Controller.getTidakLulus(KodeMK, user);
        JOptionPane.showMessageDialog(null, "Tidak lulus = " + tidakLulus[0] + "\nYang mengambil Matkul = " + tidakLulus[1]);
    }

    public static void printMatkulAmbil(ArrayList<User> user) {
        String NIM = JOptionPane.showInputDialog("Masukkan NIM: ");
        ArrayList<MatkulAmbil> matkulDiambil = Controller.getMatkulAmbil(NIM, user);

        String str = "";
        for (MatkulAmbil matkul : matkulDiambil) {
            str += matkul.toString();
        }
        
        JOptionPane.showMessageDialog(null, str);
    }

    public static void printJamDosen(ArrayList<User> user) {
        String NIK = JOptionPane.showInputDialog("Masukkan NIK: ");
        int[] jam = Controller.getJamDosen(NIK, user);
        JOptionPane.showMessageDialog(null, "Jam mengajar Dosen dengan NIK " + NIK + " adalah " + jam[0] + " dan dia hadir sebanyak " + jam[1]);
    }

    public static void printGaji(ArrayList<User> user) {
        String NIK = JOptionPane.showInputDialog("Masukkan NIK: ");
        Double gaji = Controller.getGaji(NIK, user);
        JOptionPane.showMessageDialog(null, "Gaji seorang Staff dengan NIK " + NIK + " adalah " + gaji);
    }
}
