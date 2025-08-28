package lec6_arrays;

import java.util.Scanner;

public class ex2_ReverseanArray 
{

    public static void reverse(int[] arr) 
    {
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) 
        {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp; 
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array: ");
        int number = sc.nextInt();
        
        int [] arr =  new int[number];
        for (int i = 0; i < number; i++) 
        {
            System.out.print("Arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Initial array: ");
        for (int i = 0; i < number; i++) 
        {
            System.out.println(arr[i] + " ");
        }
        reverse(arr);
        System.out.println("Array when reversed: ");
        for (int i = 0; i < number; i++) 
        {
            System.out.println(arr[i] + " ");
        }
    }
}
