public class Student {
    private  int studentId;
    private  String studentName;
    private  float marks;
    private  char resdentialStatus;
    private  int yearOffEngg;
    String status;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public float getMarks() {
        return marks;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public String getResdentialStatus() {
        if (resdentialStatus == 'D' || resdentialStatus == 'd') {
            return "Day Scholors";

        }
        else {
            return "Hostellers";
        }
    }

    public void setResdentialStatus(char resdentialStatus) {
        this.resdentialStatus = resdentialStatus;
    }

    public int getYearOffEngg() {
        return yearOffEngg;
    }

    public void setYearOffEngg(int yearOffEngg) {
        this.yearOffEngg = yearOffEngg;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", marks=" + marks +
                ", resdentialStatus=" + resdentialStatus +
                ", yearOffEngg=" + yearOffEngg +
                '}';
    }
}
