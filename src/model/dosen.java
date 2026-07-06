package model;

public class dosen extends person {

   private int IDdosen;
   private String nidn;
   private String expertise;

    public int getIDdosen() {
    return IDdosen;
    }

    public void setIDdosen(int IDdosen) {
    this.IDdosen = IDdosen;
    }

    public dosen(String idCard, String name, String nidn, String expertise) {
        super(idCard, name);
        this.nidn = nidn;
        this.expertise = expertise;
    }

    public String getNidn() {
        return nidn;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    @Override
    public String toString() {
        return name;
    }
}