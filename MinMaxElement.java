//import java.util.Scanner;
//public class MinMaxElement {
//    public static void findMinMax(int[] numbers) {
//        if (numbers == null || numbers.length == 0) {
//            System.out.println(" Invalid Array");
//            return;
//        }
//        int min = numbers[0];
//        int max = numbers[0];
//        for (int i = 1; i < numbers.length; i++) {
//            if (numbers[i] < min) {
//                min = numbers[i];
//            }
//            if (numbers[i] > max) {
//                max = numbers[i];
//            }
//        }
//        System.out.println("Min: " + min + ", Max: " + max);
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter number of elements: ");
//        int size = sc.nextInt();
//        if (size <= 0) {
//            System.out.println("Invalid Array Size");
//            return;
//        }
//        int[] numbers = new int[size];
//        System.out.print( size + " integers:");
//        for (int i = 0; i < size; i++) {
//            numbers[i] = sc.nextInt();
//        }
//        findMinMax(numbers);
//        sc.close();
//    }
//}


import java.util.Scanner;

public class MinMaxElement {
    public static void findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Invalid Array");
            return;
        }
        int min = arr[0], max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Invalid Array");
            return;
        }
        int[] arr = new int[size];
        for (int i = 0; i < size; i++)
            arr[i] = sc.nextInt();

        findMinMax(arr);
        sc.close();
    }
}



