package Model.classes;

import java.util.ArrayList;

public class Sarjana extends Mahasiswa{
    private ArrayList<MatkulAmbil> mataKuliah;

    public Sarjana(String nama, String alamat, String TTL, String telepon, String NIM, String jurusan, ArrayList<MatkulAmbil> mataKuliah) { 
        super(nama, alamat, TTL, telepon, NIM, jurusan);
        this.mataKuliah = mataKuliah;
    }
    
    public ArrayList<MatkulAmbil> getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(ArrayList<MatkulAmbil> mataKuliah) {
        this.mataKuliah = mataKuliah;
    }
    
    @Override
    public String toString() {
        String str ="";
        for (MatkulAmbil matkul : mataKuliah) {
            str += matkul.toString();
        }
        return super.toString() + "\nList Matakuliah: " + str;
    }
}
