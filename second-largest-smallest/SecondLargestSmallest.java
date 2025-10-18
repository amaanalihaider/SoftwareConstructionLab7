/*
 * Second Largest & Smallest Finder
 * Author: Syed Amaan Ali
 * Lab 7 - Software Construction
 */

import java.util.Scanner;

public class SecondLargestSmallest {
    private Scanner scanner = new Scanner(System.in);
    
    public void execute() {
        System.out.println("================================================================");
        System.out.println("           [*] SECOND LARGEST & SMALLEST FINDER               ");
        System.out.println("                  Created by: Syed Amaan Ali                  ");
        System.out.println("================================================================");
        
        System.out.print(">> Enter array size: ");
        int size = scanner.nextInt();
        
        if (size < 2) {
            System.out.println("[WARNING] Array must have at least 2 elements!");
            return;
        }
        
        int[] arr = new int[size];
        System.out.println(">> Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print("   Element " + (i+1) + ": ");
            arr[i] = scanner.nextInt();
        }
        
        findSecondValues(arr);
    }
    
    private void findSecondValues(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        
        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
            
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num < secondSmallest && num != smallest) {
                secondSmallest = num;
            }
        }
        
        System.out.println("\n>> RESULTS:");
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("| Input Array: " + java.util.Arrays.toString(arr));
        System.out.println("| Second Largest: " + secondLargest);
        System.out.println("| Second Smallest: " + secondSmallest);
        System.out.println("| [SUCCESS] Analysis completed by Syed Amaan Ali's algorithm");
        System.out.println("+--------------------------------------------------------------+");
    }
}