import java.util.Scanner;

public class ArrayAddress {
    public static void main(String[] args) {

        try (java.util.Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of dimensions: ");
            int n = sc.nextInt();
            
            System.out.print("Enter base address: ");
            long base = sc.nextLong();
            
            System.out.print("Enter element size: ");
            int elementSize = sc.nextInt();
            
            // Read sizes directly (NOT upper bounds)
            int[] sizes = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter size of dimension " + (i + 1) + ": ");
                sizes[i] = sc.nextInt();
            }
            
            int[] target = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter index for dimension " + (i + 1) + ": ");
                target[i] = sc.nextInt();
            }
            
            // Row-major address calculation
            long address = base;
            long multiplier = 1;
            
            for (int i = n - 1; i >= 0; i--) {
                address += target[i] * multiplier * elementSize;
                multiplier *= sizes[i];
            }
            
            System.out.println("\nCalculated address: " + address);
        }
    }
}
