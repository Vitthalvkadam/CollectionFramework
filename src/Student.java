public class Student {

    private int id;
    private String name;
    private String Department;
    private double marks;

    public Student(int id, String name, String department, double marks){
        this.name = name;
        this.id = id;
        this.Department = department;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getDepartment() {
        return Department;
    }

    public double getMarks() {
        return marks;
    }

    public String toString(){
        return "ID=" + id +
                ", Name=" + name +
                ", Department=" + Department +
                ", Marks=" + marks;
    }
}
