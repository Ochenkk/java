import java.util.Scanner;

public class ArrayMinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read size of array (at least 10)
        System.out.print("Enter number of elements (>=10): ");
        int n = sc.nextInt();

        if (n < 10) {
            System.out.println("Please enter at least 10 elements.");
            return;
        }

        int[] arr = new int[n];

        // Read elements
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Initialize
        int smallest = arr[0];
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        // Find smallest and largest
        for (int i = 1; i < n; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
            if (arr[i] > largest) {
                secondLargest = largest; // update second largest
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        // Print results
        System.out.println("Smallest element: " + smallest);
        System.out.println("Largest element: " + largest);

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element (all elements are same).");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }

        sc.close();
    }
}
