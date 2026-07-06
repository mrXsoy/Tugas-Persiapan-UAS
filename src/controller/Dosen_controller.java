package controller;

import DAO.dosenDAO;
import model.dosen;
import java.util.List;

public class Dosen_controller {

    private final dosenDAO dao;

    public Dosen_controller() {
        dao = new dosenDAO();
    }

    public void tambah(String idCard, String name, String nidn, String expertise) {
        dao.tambah(new dosen(idCard, name, nidn, expertise));
    }

    public void update(int idDosen, String idCard, String name, String nidn, String expertise) {
        dosen d = new dosen(idCard, name, nidn, expertise);
        d.setIDdosen(idDosen);
        dao.update(d);
    }

    public void hapus(int idDosen) {
        dao.hapus(idDosen);
    }

    public List<dosen> page(int limit, int offset) {
        return dao.page(limit, offset);
    }

    public List<dosen> cari(String keyword, int limit, int offset) {
        return dao.cari(keyword, limit, offset);
    }

    public int count() {
        return dao.count();
    }

    public int countCari(String keyword) {
        return dao.countCari(keyword);
    }
}