package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) {

        int start = 10;
        System.out.println("Starting countdown...");

        for (int i = start; i>= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Blast off!");
    }
}
