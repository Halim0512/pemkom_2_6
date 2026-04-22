package com.mycompany.absensi;

public class User {

    private String uidRfid;
    private String idKaryawan;
    private String namaLengkap;
    private String nim;
    private String programStudi;

    public User() {
    }

    public User(String uidRfid, String idKaryawan, String namaLengkap, String programStudi, String nim) {
        this.uidRfid = uidRfid;
        this.idKaryawan = idKaryawan;
        this.namaLengkap = namaLengkap;
        this.programStudi = programStudi;
        this.nim = nim;
    }

    public String getUidRfid() {
        return uidRfid;
    }

    public void setUidRfid(String uidRfid) {
        this.uidRfid = uidRfid;
    }

    public String getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(String idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    @Override
    public String toString() {
        return "Karyawan{" +
                "uidRfid=" + uidRfid +
                ", idKaryawan=" + idKaryawan +
                ", namaLengkap=" + namaLengkap +
                ", nim=" + nim +
                ", programStudi=" + programStudi +
                '}';
    }
}