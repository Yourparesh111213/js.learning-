import java.util.Scanner;
public class parcentagecal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the total marks: ");
        float totalMarks = scanner.nextFloat();
        System.out.println("Enter the marks obtained: ");
        float marksObtained = scanner.nextFloat();
        float percentage = calculatePercentage(totalMarks, marksObtained);
        System.out.println("The percentage is: " + percentage + "%");
        scanner.close();
        
    }
    public static float calculatePercentage(float total, float obtained) {
        return (obtained / total) * 100;
    }
}