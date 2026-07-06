package model;

public class KRS {

    private int krsID;
    private Mahasiswa mahasiswa;
    private Course course;
    private dosen dosen;
    private int semester;
    private double score;
    private String grade;

    public KRS() {
    }

    public KRS(Mahasiswa mahasiswa, Course course, dosen dosen,
               int semester, double score) {
        this.mahasiswa = mahasiswa;
        this.course = course;
        this.dosen = dosen;
        this.semester = semester;
        setScore(score);
    }

    private String Grade(double score) {
        if (score >= 90) {
            return "A+";
        } else if (score >= 85) {
            return "A";
        } else if (score >= 75) {
            return "B";
        } else if (score >= 65) {
            return "C";
        }
        return "D";
    }

    public int getKrsID() {
        return krsID;
    }

    public void setKrsID(int krsID) {
        this.krsID = krsID;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public dosen getDosen() {
        return dosen;
    }

    public void setDosen(dosen dosen) {
        this.dosen = dosen;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
        this.grade = Grade(score);
    }

    public String getGrade() {
        return grade;
    }
}