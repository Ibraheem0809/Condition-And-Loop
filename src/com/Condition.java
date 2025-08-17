package com;

import java.util.Scanner;

public class Condition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary: ");
        int salary = input.nextInt();
        if (salary > 10000 && salary < 20000){
            salary += 2000;
        }else if (salary > 20000){
            salary +=  1000;
        }else {
            salary += 3000;
        }
        System.out.println(salary);
    }
}
