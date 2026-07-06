package model;

public class Course {

    private int courseID;
    private String courseName;
    private String code;
    private int sks;
    private int semester;

    public Course(String courseName, String code, int sks, int semester) {
        this.courseName = courseName;
        this.code = code;
        this.sks = sks;
        this.semester = semester;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getSKS() {
        return sks;
    }

    public void setSKS(int sks) {
        this.sks = sks;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    @Override
    public String toString() {
        return courseName;
    }
}