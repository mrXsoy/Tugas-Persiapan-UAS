package model;

import java.util.ArrayList;

public class Mahasiswa extends person {

    private int IDMahasiswa;
    private String nim;
    private String studyProgram;
    private ArrayList<KRS> krsList;

    public Mahasiswa(String idCard, String name, String nim, String studyProgram) {
        super(idCard, name);
        this.nim = nim;
        this.studyProgram = studyProgram;
        this.krsList = new ArrayList<>();
    }

    public int getIDMahasiswa() {
        return IDMahasiswa;
    }

    public void setIDMahasiswa(int IDMahasiswa) {
        this.IDMahasiswa = IDMahasiswa;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }
  
    public ArrayList<KRS> getKrsList() {
        return krsList;
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);
    }

    @Override
    public String toString() {
        return getName();
    }
}