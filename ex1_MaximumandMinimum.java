package lec6_arrays;

import java.util.Scanner;

public class ex1_MaximumandMinimum 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
        {
            System.out.print("Arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < n; i++)
        {
            if(max < arr[i])
            max = arr[i];
        }
        for (int i = 0; i < n; i++)
        {
            if (min > arr[i])
            min = arr[i];
        }
        System.out.println("Max: " + max + "| Min: " + min);
    }
}
