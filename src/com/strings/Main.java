// Java program to check if text ends with these symbols

package com.strings;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating string to check with witch symbols it ends
        String str = "Hello World";

        // Checking if ends with ´llo´
        System.out.println("Ends with ´llo´ " + str.endsWith("llo")); // Output: false

        // Checking if ends with ´llo´
        System.out.println("Ends with ´rld´ " + str.endsWith("rld")); // Output: true

        // Checking if ends with ´llo´
        System.out.println("Ends with ´ald´ " + str.endsWith("ald")); // Output: false

        // Checking if ends with ´llo´
        System.out.println("Ends with ´ World´ " + str.endsWith(" World")); // Output: true
    }
}