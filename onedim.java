import java.util.Scanner;

class add2n1darr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int a[] = new int[n];
        int b[] = new int[n];
        int c[] = new int[n];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second array elements:");
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        // Adding two arrays
        for (int i = 0; i < n; i++) {
            c[i] = a[i] + b[i];
        }

        System.out.println("Sum of two arrays:");
        for (int i = 0; i < n; i++) {
            System.out.println(c[i]);
        }

        sc.close();
    }
}