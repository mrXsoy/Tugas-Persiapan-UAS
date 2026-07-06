package controller;

import DAO.CourseDAO;
import model.Course;
import java.util.List;

public class Course_Controller {

    private final CourseDAO dao;

    public Course_Controller() {
        dao = new CourseDAO();
    }

    public void tambah(String courseName, String code, int sks, int semester) {
        dao.tambah(new Course(courseName, code, sks, semester));
    }

    public void update(int courseID, String courseName, String code, int sks, int semester) {
        Course c = new Course(courseName, code, sks, semester);
        c.setCourseID(courseID);
        dao.update(c);
    }

    public void hapus(int courseID) {
        dao.hapus(courseID);
    }

    public List<Course> page(int limit, int offset) {
        return dao.page(limit, offset);
    }

    public List<Course> cari(String keyword, int limit, int offset) {
        return dao.cari(keyword, limit, offset);
    }

    public int count() {
        return dao.count();
    }

    public int countCari(String keyword) {
        return dao.countCari(keyword);
    }
}