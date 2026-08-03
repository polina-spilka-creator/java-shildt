package shildt.chapter5controlstatements.iteration;

import java.util.Scanner;

public class LoopForPrimeNumber {
    public static void main(String[] args) throws java.io.IOException {
        int n;
        boolean isPrime;
        System.out.println("Enter number");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();


        if(n < 2) isPrime = false;
        else isPrime = true;

        for (int i = 2; i <= n/i; i++){
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(n + " is Prime");
        } else System.out.println(n + " is not Prime");
    }
}


