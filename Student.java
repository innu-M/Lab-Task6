public class Student {

    private  int studentId;
    private  String studentName;
    private String major;

    public Student(int studentId, String studentName, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.major = major;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getMajor() {
        return major;
    }
    public String getStudentName() {
        return studentName;
    }
    public String toString() {
        return "\nStudentID : " + studentId + "\n StudentName : " + studentName + "\n Major : " + major + "\n";
    }

    @Override
    public boolean equals(Object o) {


        if (this == o)
            return true;

        if (!(o instanceof Student))
            return false;
        Student student = (Student) o;
        return studentId == student.getStudentId();
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(getStudentId());
    }

}
