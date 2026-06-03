package CalculateAverage;

public class Student {
    private String stuID;
    private String name;
    private int[] marks = new int[3];   // -- fixed size = 3

    public Student(String stuID, String name, int mark1, int mark2, int mark3) {
        this.stuID = stuID;
        this.name = name;

        marks[0] = mark1;
        marks[1] = mark2;
        marks[2] = mark3;
    }

    public Student(String stuID, String name) {
        this.stuID = stuID;
        this.name = name;
    }

    public String getStuID() {
        return stuID;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }
}
