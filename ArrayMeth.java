import java.util.Arrays;

public class ArrayMeth {

    public static void main(String[] args) {
      
        // Data must be initialized inside a method
        double[] salaries = { 45000, 62000, 38000, 71000, 55000 };

        // Calling the average method
        try {
            System.out.printf("Average salary: KES %,.0f%n", average(salaries));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Calling the bonus method
        double[] withBonus = applyBonus(salaries, 10.0); 
        System.out.println("After 10% bonus: " + Arrays.toString(withBonus));
    }

    // Method to calculate average
    public static double average(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        double sum = 0;
        for (double v : values) {
            sum += v;
        }
        return sum / values.length;
    }

    // Method to apply bonus and return a new array
    public static double[] applyBonus(double[] salaries, double bonusPercent) {
        double[] result = new double[salaries.length]; 

        for (int i = 0; i < salaries.length; i++) {
            result[i] = salaries[i] * (1 + bonusPercent / 100);
        }
        return result;
    }
}