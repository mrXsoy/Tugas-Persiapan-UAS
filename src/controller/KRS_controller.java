package controller;

import DAO.KRS_DAO;
import java.util.List;
import model.Course;
import model.KRS;
import model.Mahasiswa;
import model.dosen;

public class KRS_controller {

    private final KRS_DAO dao;

    public KRS_controller() {
        dao = new KRS_DAO();
    }

   public void tambah(Mahasiswa mahasiswa, Course course, dosen dosen,
                       int semester, double score) {

        dao.tambah(new KRS(mahasiswa, course, dosen, semester, score)); 
    }

    public void update(int idKrs, Mahasiswa mahasiswa, Course course,
                       dosen dosen, int semester, double score) {

        KRS krs = new KRS(mahasiswa, course, dosen, semester, score);
        krs.setKrsID(idKrs);
        dao.update(krs);
    }

    public void hapus(int idKrs) {
        dao.hapus(idKrs);
    }

    public List<KRS> page(int limit, int offset) {
        return dao.page(limit, offset);
    }

    public List<KRS> cari(String keyword, int limit, int offset) {
        return dao.cari(keyword, limit, offset);
    }

    public int count() {
        return dao.count();
    }

    public int countCari(String keyword) {
        return dao.countCari(keyword);
    }
}