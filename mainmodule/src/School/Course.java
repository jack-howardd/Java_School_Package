package School;

public class Course {
    private String dept;
    private int courseNum;
    private int creditHours;

    public Course(String dept, int courseNum, int creditHours) {
        this.dept = dept;
        this.courseNum = courseNum;
        this.creditHours = creditHours;
    }

    public String toString(){
        return "dept = " + this.dept + ", courseNum = " + this.courseNum + ", creditHours = " + this.creditHours;
    }
}
