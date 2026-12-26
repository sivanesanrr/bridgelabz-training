import java.util.Scanner;

// Rocket launch countdown using a while loop
class RocketCountdownWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the starting countdown value
        System.out.print("Enter the countdown starting number: ");
        int counter = input.nextInt();

        // Count down to 1
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}
