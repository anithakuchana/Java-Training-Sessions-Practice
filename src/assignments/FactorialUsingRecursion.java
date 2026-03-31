package assignments;

public class FactorialUsingRecursion {

    public static long getFactorial(int number) {

        if (number == 0 || number == 1) {
            return 1;
        }

        return number * getFactorial(number - 1);
    }

    public static void main(String[] args) {

        int number = 6;
        long result = getFactorial(number);

        System.out.println("Factorial of " + number + " is: " + result);
    }
}
