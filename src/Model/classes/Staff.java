package Model.classes;

abstract public class Staff extends User{
    private String NIK;

    public Staff(String nama, String alamat, String TTL, String telepon, String NIK) {
        super(nama, alamat, TTL, telepon);
        this.NIK = NIK;
    }

    public String getNIK() {
        return NIK;
    }

    public void setNIM(String NIK) {
        this.NIK = NIK;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNIK: " + getNIK();
    }
}
