//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student student = new Student();

        student.setStudentId(1001);
        student.setStudentName("jacob");
        student.setMarks(80);
        student.setResdentialStatus('H');
        student.setYearOffEngg(3);

        System.out.println(student);
        System.out.println(student.getResdentialStatus());

    }
}