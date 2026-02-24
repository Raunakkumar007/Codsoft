public class Student {

    private String name;
    private int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getTotalMarks() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum;
    }

    public double getAveragePercentage() {
        return getTotalMarks() / (double) marks.length;
    }
}