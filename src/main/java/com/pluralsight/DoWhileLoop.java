package com.pluralsight;

public class DoWhileLoop {
    public static void main(String[] args) {

        int count = 1;
        do {
            System.out.println("Current count: " + count);
            count = count + 1;
        } while (count <=5);
        System.out.println("Loop finished. Final count: " + count);
        }
    }
