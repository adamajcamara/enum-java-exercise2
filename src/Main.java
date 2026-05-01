import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Using Scanner method
        Scanner scan = new Scanner(System.in);

        // Asking for user input
        System.out.println("Enter a student level:");
        String input = scan.nextLine().toUpperCase();
        // .toUpperCase(); converts user entered level to upper case


        // Converting String text to enum
        StudentLevel level = StudentLevel.valueOf(input);

        // Printing values
        System.out.println(level);
        System.out.println(level.getCode());

        // Switch Statement
        switch (level) {
            case FRESHMAN:
                System.out.println("Welcom to university");
                break;

            case SOPHOMORE:
                System.out.println("Keep improving");
                break;
            case JUNIOR:
                System.out.println("Internship time");
                break;
            case SENIOR:
                System.out.println("Prepare for graduation");
                break;
            default:
                System.out.println("Level does not exist");


                // Looping across levels
                for (StudentLevel l : StudentLevel.values()) {
                    System.out.println(l);
                }
        }


    }
}