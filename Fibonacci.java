/*
 * Created by: MFROB
 * Created on: Dec 1st 2026
 * This program reads term numbers from input.txt, uses a recursive
 * function to calculate each Fibonacci term, and writes the
 * results to output.txt.
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Calculates Fibonacci terms recursively.
 */
public class Fibonacci {

    /**
     * Returns the term at n in the Fibonacci Sequence.
     */
    public static int recFib(int n) {
        if (n <= 1) {
            return n;
        }
        return recFib(n - 1) + recFib(n - 2);
    }

    /**
     * Reads input.txt and writes the results to output.txt.
     */
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("input.txt"));
            PrintWriter output = new PrintWriter(new FileWriter("output.txt"));

            while (input.hasNextLine()) {
                String line = input.nextLine().trim();

                if (line.isEmpty()) {
                    output.println("Error: blank line");
                } else if (line.split("\\s+").length > 1) {
                    output.println("Error: more than one value");
                } else {
                    try {
                        int term = Integer.parseInt(line);
                        if (term < 0) {
                            output.println("Error: negative number");
                        } else {
                            output.println(term + "  " + recFib(term));
                        }
                    } catch (NumberFormatException error) {
                        output.println("Error: not a number");
                    }
                }
            }

            input.close();
            output.close();
        } catch (IOException error) {
            System.out.println("File error: " + error.getMessage());
        }
    }
}