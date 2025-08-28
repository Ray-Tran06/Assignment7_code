package lec6_arrays;

import java.util.Scanner;

public class ex3_CountOccurrences
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Initial array: ");
        for (int i = 0; i < n; i++) 
        {
            System.out.print(arr[i] + " ");
        }
        
        Scanner f = new Scanner(System.in);
        System.out.print("input number: ");
        int x = f.nextInt();
        
        int count = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i] == x)
                count++;
        }
        System.out.println("Array " + x + " number to find " + count );
    }
}
