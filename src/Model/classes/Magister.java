package Model.classes;

import java.util.ArrayList;

public class Magister extends Mahasiswa{
    private ArrayList<MatkulAmbil> mataKuliah;
    private String judulTesis;

    public Magister(String nama, String alamat, String TTL, String telepon, String NIM, String jurusan, ArrayList<MatkulAmbil> mataKuliah, String judulTesis) {
        super(nama, alamat, TTL, telepon, NIM, jurusan);
        this.mataKuliah = mataKuliah;
        this.judulTesis = judulTesis;
    }

    public ArrayList<MatkulAmbil> getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(ArrayList<MatkulAmbil> mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public String getJudulTesis() {
        return judulTesis;
    }

    public void setJudulTesis(String judulTesis) {
        this.judulTesis = judulTesis;
    }

    @Override
    public String toString() {
        String str ="";
        for (MatkulAmbil matkul : mataKuliah) {
            str += matkul.toString();
        }
        return super.toString() + "\nList Matakuliah: " + str + "\nJudul Tesis: " + getJudulTesis();
    }
}
