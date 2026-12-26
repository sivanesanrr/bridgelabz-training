class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int students = 3;

        // Split pens evenly and find leftovers
        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pen not distributed is " + remainingPens);
    }
}
