package com.yurii.pavlenko;

public class SpaceShipLaunch {
    public static void main(String[] args) {
        // Initialize the variable for countdown
        int countdown = 3;

        // The while loop runs as long as countdown is greater than 0
        while (countdown > 0) {
            // Output the current value of countdown
            System.out.println(countdown);

            // Decrease the value of countdown by 1
            countdown--;
        }

        // After the loop finishes, print the start message
        System.out.println("Start!");
    }
}
