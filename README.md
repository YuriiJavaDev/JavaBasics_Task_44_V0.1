# Spaceship Launch (JavaBasics_Task_44_V0.1)

## 📖 Description
This project simulates a spaceship ignition sequence. It utilizes a **While Loop** to perform a controlled reverse countdown from a starting value to one, followed by a launch signal.

The goal is to master iterative control structures and understand the lifecycle of a loop, including initialization, condition checking, and state mutation.

## 📋 Requirements Compliance
Task 44:
**Create a while loop that outputs a countdown from 3 to 1.**

**Requirements:**
- Initialize an `int` variable for the countdown.
- Use a `while` loop that executes as long as the countdown is greater than 0.
- Print each countdown number on a new line.
- Decrement the countdown value by 1 in each iteration.
- Output the message "Start!" after the loop completes.

## 🚀 Architectural Stack
- **Iterative Control Flow**: Implementation of repeated execution logic using the `while` keyword.
- **State Mutation**: Utilization of the decrement operator (`--`) to manage the loop's counter.
- **Console Stream Handling**: Sequential output to the standard system console.

## 🏗️ Implementation Details
- **Logic Flow**: The program checks the condition before each iteration, ensuring the loop terminates precisely at 0.
- **Variable Lifecycle**: The `countdown` variable is local to the main method, ensuring clean memory management for this utility.
- **⚠️ Clean Code Warning**: While a `for` loop is often preferred for known ranges, the `while` loop used here perfectly demonstrates fundamental condition-based iteration logic.

## 🛠 Features
* **Reverse Chronological Sorting**: Effectively handles descending numerical sequences.
* **Termination Safety**: Explicit condition prevents infinite loop scenarios.
* **Final State Trigger**: Executes a specific action ("Start!") immediately upon loop conclusion.

## 📋 Expected result
```text
3
2
1
Start!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── SpaceShipLaunch.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

/**
 * SpaceShipLaunch: A simple countdown system.
 * Demonstrates the use of a while loop to perform
 * a reverse countdown for a spaceship launch.
 */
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
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
