import java.util.Scanner;

// Determines whether a person is eligible to vote based on age
class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int votingAge = 18;

        // Read the person's age
        System.out.print("Enter the person's age: ");
        int age = input.nextInt();

        // Check eligibility and display the message
        if (age >= votingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        input.close();
    }
}
