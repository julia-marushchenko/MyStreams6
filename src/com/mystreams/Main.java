/**
 *  Java program to summarise all numbers from ArrayList using streams.
 */

package com.mystreams;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Collection to store numbers.
        List<Integer> numbers = new ArrayList<>();

        // Adding numbers.
        numbers.add(2);
        numbers.add(1);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        // Printing sum of all numbers.
        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());

    }
}
