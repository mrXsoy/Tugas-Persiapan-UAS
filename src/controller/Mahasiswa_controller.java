package controller;

import DAO.MahasiswaDAO;
import model.Mahasiswa;
import java.util.List;

public class Mahasiswa_controller {

    private final MahasiswaDAO dao;

    public Mahasiswa_controller() {
        dao = new MahasiswaDAO();
    }

    public void tambah(String idCard, String name, String nim, String studyProgram) {
        dao.tambah(new Mahasiswa(idCard, name, nim, studyProgram));
    }

    public void update(int idMahasiswa, String idCard, String name, String nim, String studyProgram) {
        Mahasiswa m = new Mahasiswa(idCard, name, nim, studyProgram);
        m.setIDMahasiswa(idMahasiswa);
        dao.update(m);
    }

    public void hapus(int idMahasiswa) {
        dao.hapus(idMahasiswa);
    }

    public List<Mahasiswa> page(int limit, int offset) {
        return dao.page(limit, offset);
    }

    public List<Mahasiswa> cari(String keyword, int limit, int offset) {
        return dao.cari(keyword, limit, offset);
    }

    public int count() {
        return dao.count();
    }

    public int countCari(String keyword) {
        return dao.countCari(keyword);
    }
}