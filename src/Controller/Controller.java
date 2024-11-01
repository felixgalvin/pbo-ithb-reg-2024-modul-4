package Controller;

import java.util.ArrayList;

import Model.classes.*;
import Model.enums.Status;

public class Controller {

    public static User getUser(String name, ArrayList<User> user) {
        for (User user2 : user) {
            if (user2.getName().equalsIgnoreCase(name)) {
                return user2;
            }
        }
        return null;
    }

    public static Double getNilaiAkhir(String NIM, String Kode, ArrayList<User> user) {
        Double rata = 0.0;

        for (User user2 : user) {
            if (user2 instanceof Mahasiswa) {
                Mahasiswa mhs = (Mahasiswa) user2;
                if (mhs.getNIM().equals(NIM)) {
                    if (mhs instanceof Sarjana || mhs instanceof Magister) {
                        ArrayList<MatkulAmbil> matkul = null;

                        if (mhs instanceof Sarjana) {
                            Sarjana srj = (Sarjana) mhs;
                            matkul = srj.getMataKuliah();
                        } else {
                            Magister mgs = (Magister) mhs;
                            matkul = mgs.getMataKuliah();
                        }

                        for (MatkulAmbil matkul2 : matkul) {
                            if (matkul2.getMataKuliah().getKode().equals(Kode)) {
                                rata = Double.valueOf((matkul2.getN1() + matkul2.getN2() + matkul2.getN3()) / 3);
                                return rata;
                            }
                        }

                    } else if (mhs instanceof Doktor) {
                        Doktor dktr = (Doktor) mhs;
                        rata = Double.valueOf((dktr.getNilaiS1() + dktr.getNilaiS2() + dktr.getNilaiS3()) / 3);
                    }
                }
            }
        }

        return rata;
    }

    public static Double getNAMatkul(String Kode, ArrayList<User> user) {
        Double rata = 0.0;
        int count = 0;

        for (User user2 : user) {
            if (user2 instanceof Mahasiswa) {
                Mahasiswa mhs = (Mahasiswa) user2;
                ArrayList<MatkulAmbil> matkul = null;

                if (mhs instanceof Sarjana) {
                    Sarjana srj = (Sarjana) mhs;
                    matkul = srj.getMataKuliah();
                } else {
                    Magister mgs = (Magister) mhs;
                    matkul = mgs.getMataKuliah();
                }

                for (MatkulAmbil matkul2 : matkul) {
                    if (matkul2.getMataKuliah().getKode().equals(Kode)) {
                        rata += Double.valueOf((matkul2.getN1() + matkul2.getN2() + matkul2.getN3()) / 3);
                        count++;
                    }
                }
            }
        }
        return rata/count;
    }

    public static int[] getTidakLulus(String Kode, ArrayList<User> user) {
        int[] jumlahTidakLulus = new int[2];
        int count = 0;
        int tidakLulus = 0;

        for (User user2 : user) {
            if (user2 instanceof Mahasiswa) {
                Mahasiswa mhs = (Mahasiswa) user2;
                ArrayList<MatkulAmbil> matkul = null;

                if (mhs instanceof Sarjana) {
                    Sarjana srj = (Sarjana) mhs;
                    matkul = srj.getMataKuliah();
                } else {
                    Magister mgs = (Magister) mhs;
                    matkul = mgs.getMataKuliah();
                }

                for (MatkulAmbil matkul2 : matkul) {
                    count++;
                    if (matkul2.getMataKuliah().getKode().equals(Kode)) {
                        if (Double.valueOf((matkul2.getN1() + matkul2.getN2() + matkul2.getN3()) / 3) < 56) {
                            tidakLulus++;
                        }
                    }
                }
            }
        }
        jumlahTidakLulus[0] = tidakLulus;
        jumlahTidakLulus[1] = count;
        return jumlahTidakLulus;
    }

    public static ArrayList<MatkulAmbil> getMatkulAmbil(String NIM, ArrayList<User> user) {
        for (User user2 : user) {
            if (user2 instanceof Mahasiswa) {
                Mahasiswa mhs = (Mahasiswa) user2;
                if (mhs.getNIM().equals(NIM)) {
                    ArrayList<MatkulAmbil> matkul = null;

                    if (mhs instanceof Sarjana) {
                        Sarjana srj = (Sarjana) mhs;
                        matkul = srj.getMataKuliah();
                    } else {
                        Magister mgs = (Magister) mhs;
                        matkul = mgs.getMataKuliah();
                    }
                    return matkul;
                }
            }
        }

        return null;
    }

    public static int[] getJamDosen(String NIK, ArrayList<User> user) {
        int[] jamDanPresensi = new int[2];
        int count = 0;
        int jam = 0;

        for (User user2 : user) {
            if (user2 instanceof Dosen) {
                Dosen dsn = (Dosen) user2;
                if (dsn.getNIK().equals(NIK)) {
                    for (MatkulAjar matkul : dsn.getListMatkul()) {
                        for (PresensiStaff presensi : matkul.getPresensiStaff()) {
                            if (presensi.getStatus().equals(Status.HADIR)) {
                                count++;
                                jam += matkul.getMataKuliah().getSKS();
                            }
                        }
                    }

                    jamDanPresensi[0] = jam;
                    jamDanPresensi[1] = count;
                    return jamDanPresensi;
                }
            }
        }

        return null;
    }

    public static Double getGaji(String NIK, ArrayList<User> user) {
        double gaji = 0;
        int jumlahHadir = 0;

        for (User user2 : user) {
            if (user2 instanceof Dosen) {
                Dosen dsn = (Dosen) user2;
                if (dsn.getNIK().equals(NIK)) {
                    if (dsn instanceof DosenTetap) {
                        DosenTetap dt = (DosenTetap) dsn;
                        for (MatkulAjar matkul : dt.getListMatkul()) {
                            for (PresensiStaff presensi : matkul.getPresensiStaff()) {
                                if (presensi.getStatus().equals(Status.HADIR)) {
                                    jumlahHadir++;
                                }
                            }
                        }
                       
                        gaji = dt.getSalary() + (jumlahHadir*25000);
                    } else {
                        DosenHonorer dh = (DosenHonorer) dsn;
                        for (MatkulAjar matkul : dh.getListMatkul()) {
                            for (PresensiStaff presensi : matkul.getPresensiStaff()) {
                                if (presensi.getStatus().equals(Status.HADIR)) {
                                    jumlahHadir++;
                                }
                            }
                        }

                        gaji = jumlahHadir * dh.getHonorPerSKS();
                    }
                }
            } else if (user2 instanceof Karyawan) {
                Karyawan krywn = (Karyawan) user2;
                for (PresensiStaff presensi : krywn.getListPresensiStaff()) {
                    if (presensi.getStatus().equals(Status.HADIR)) {
                        jumlahHadir++;
                    }
                }

                gaji = jumlahHadir / 22 * krywn.getSalary();
            } 
        }

        return gaji;
    }
}
