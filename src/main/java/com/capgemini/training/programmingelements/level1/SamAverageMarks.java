class SamAverageMarks {
    public static void main(String[] args) {
        // Sam's marks in each subject out of 100
        int maths = 94;
        int physics = 95;
        int chemistry = 96;
        int subjectCount = 3;

        // Compute average in PCM using floating-point division
        double totalMarks = maths + physics + chemistry;
        double average = totalMarks / subjectCount;

        System.out.println("Sam's average mark in PCM is " + average);
    }
}
