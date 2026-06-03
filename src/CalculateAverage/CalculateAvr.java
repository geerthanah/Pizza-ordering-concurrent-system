package CalculateAverage;

import java.util.concurrent.Callable;

public class CalculateAvr implements Callable<Double> {

    private Student student;

    public CalculateAvr(Student student) {
        this.student = student;
    }

    @Override
    public Double call() throws Exception {
        int total = 0;
        int[] marks = student.getMarks();

        for (int m : marks) {
            total += m;
        }

        double avg = (double) total / marks.length;

        System.out.println("Student: " + student.getName() + " average is " + avg);

        return avg;
    }
}
