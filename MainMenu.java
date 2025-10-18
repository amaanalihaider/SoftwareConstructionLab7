/*
 * Array Operations Lab - Software Construction
 * Author: Syed Amaan Ali
 * Created: October 2024
 * Description: Interactive menu system for various array operations
 */

import java.util.Scanner;

public class MainMenu {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("================================================================");
        System.out.println("              ARRAY OPERATIONS LABORATORY                    ");
        System.out.println("                   By: Syed Amaan Ali                        ");
        System.out.println("              Software Construction - Lab 7                  ");
        System.out.println("================================================================");
        System.out.println();
        
        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    runJavaProgram("second-largest-smallest", "SecondLargestSmallest");
                    break;
                case 2:
                    runJavaProgram("matrix-multiplication", "MatrixMultiplication");
                    break;
                case 3:
                    runJavaProgram("array-equality", "ArrayEquality");
                    break;
                case 4:
                    runJavaProgram("code-examination", "CodeExamination");
                    break;
                case 5:
                    System.out.println("================================================================");
                    System.out.println("                    Thank you for using                      ");
                    System.out.println("              Syed Amaan Ali's Array Lab!                    ");
                    System.out.println("                      Goodbye!                               ");
                    System.out.println("================================================================");
                    return;
                default:
                    System.out.println("[ERROR] Invalid choice! Please select 1-5 and try again.");
            }
            System.out.println("\n>> Press Enter to return to main menu...");
            scanner.nextLine();
            scanner.nextLine();
        }
    }

    private static void showMenu() {
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                    MAIN MENU OPTIONS                        |");
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|  1. [*] Find Second Largest and Smallest Elements          |");
        System.out.println("|  2. [*] Matrix Multiplication Calculator                   |");
        System.out.println("|  3. [*] Array Equality Comparison Tool                     |");
        System.out.println("|  4. [*] Advanced Code Examination Suite                    |");
        System.out.println("|  5. [X] Exit Application                                   |");
        System.out.println("+--------------------------------------------------------------+");
        System.out.print(">> Enter your choice (1-5): ");
    }

    private static void runJavaProgram(String folder, String className) {
        try {
            // Load the class from the specified folder
            java.net.URLClassLoader loader = new java.net.URLClassLoader(
                new java.net.URL[]{new java.io.File(folder).toURI().toURL()}
            );
            Class<?> clazz = loader.loadClass(className);
            Object instance = clazz.getDeclaredConstructor().newInstance();
            
            // Call the execute method
            java.lang.reflect.Method executeMethod = clazz.getMethod("execute");
            executeMethod.invoke(instance);
            
            loader.close();
        } catch (Exception e) {
            System.out.println("[ERROR] Error executing " + className + ": " + e.getMessage());
            System.out.println("Contact: Syed Amaan Ali for technical support");
        }
    }
}