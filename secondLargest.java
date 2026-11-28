import java.sql.Array;
import java.util.Scanner;

public class secondLargest {
    static void main() {
        Scanner numOne = new Scanner(System.in);
        System.out.print("enter number: ");
        int num1 = numOne.nextInt();

        Scanner numTwo = new Scanner(System.in);
        System.out.print("enter number: ");
        int num2 = numTwo.nextInt();

        Scanner numThree = new Scanner(System.in);
        System.out.print("enter number: ");
        int num3 = numThree.nextInt();

        Scanner numFour = new Scanner(System.in);
        System.out.print("enter number: ");
        int num4 = numFour.nextInt();

        Scanner numFive = new Scanner(System.in);
        System.out.print("enter number: ");
        int num5 = numFive.nextInt();

        int[] nums = {num1, num2, num3, num4, num5};

        int secondMax = 0;
        int max = Integer.MIN_VALUE;

        for(int num : nums){
            if(num > max){
                secondMax = max;
                max = num;
            }
        }
        System.out.printf("\nsecond largest number is: %d", secondMax);
    }
}
