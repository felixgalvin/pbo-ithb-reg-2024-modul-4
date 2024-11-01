package Model.classes;

import java.util.ArrayList;

import Model.interfaces.Action;

public class MatkulAmbil implements Action{
    private MataKuliah mataKuliah;
    private ArrayList<Presensi> presensi = new ArrayList<>();
    private int n1;
    private int n2;
    private int n3;
    
    public MatkulAmbil(MataKuliah mataKuliah, ArrayList<Presensi> presensi, int n1, int n2, int n3) {
        this.mataKuliah = mataKuliah;
        this.presensi = presensi;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(MataKuliah mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public ArrayList<Presensi> getPresensi() {
        return presensi;
    }

    public void setPresensi(ArrayList<Presensi> presensis) {
        this.presensi = presensis;
    }

    public int getN1() {
        return n1;
    }

    public void setN1(int n1) {
        this.n1 = n1;
    }

    public int getN2() {
        return n2;
    }

    public void setN2(int n2) {
        this.n2 = n2;
    }

    public int getN3() {
        return n3;
    }

    public void setN3(int n3) {
        this.n3 = n3;
    }

    public String toString() {
        String str ="";
        for (Presensi presensis : presensi) {
            str += presensis.toString();
        }
        return "\nMatakuliah: " + getMataKuliah() + "\nPresensi: " + str + "\nN1: " + getN1() + "\nN2: " + getN2() + "\nN3: " + getN3();
    }
}
