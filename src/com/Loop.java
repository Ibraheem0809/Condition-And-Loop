package com;

import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter no. of iteration:");
        int n = input.nextInt();

        // FOR LOOP
        /*
        for (int i = 1; i <= n; i++) {
            //System.out.println(i);
            System.out.println(i+": Hello, Java!");
        }
        */
        // WHILE LOOP
        /*
        int i = 1;
        while(i <= n ){
            System.out.println(i+": Hello, Java!");
            i++;
        }
         */
        // DO-WHILE LOOP
        int i = 1;
        do {
            System.out.println(i + ": Hello, Java!");
            i++;
        } while (i <= n);
        input.close();
    }
}
