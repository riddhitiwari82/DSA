


import java.util.*;

public class Amstrong {

    void amstrongno(int n) {
        int sum = 0;
        int s = n;      // original number save
        int count = 0;

        int temp = n;

        // count digits
        while (temp > 0) {
            temp = temp / 10;
            count++;
        }

        temp = n;

        // calculate sum of powers
        while (temp > 0) {
            int no = temp % 10;
            sum += (int) Math.pow(no, count);
            temp = temp / 10;
        }

        if (sum == s) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        Amstrong ob = new Amstrong();
        ob.amstrongno(n);

        sc.close();
    }
}