package lec6_arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ex5_FilterEvenNumbers 
{

    public static ArrayList<Integer> filterEven(int[] arr) {
        ArrayList<Integer> evens = new ArrayList<>();
        for (int num : arr) {
            if (num % 2 == 0) {
                evens.add(num);
            }
        }
        return evens;
    }
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> evenNumbers = filterEven(arr);
        System.out.println("Even numbers: " + evenNumbers);
    }
}