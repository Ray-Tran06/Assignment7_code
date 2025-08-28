package lec6_arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ex9_SwapTwoElementsinanArray 
{
    public static void swap(int[] arr, int index1, int index2)
    {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    public static void main(String[] args)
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
        System.out.println("Original array: " + Arrays.toString(arr));
        
        System.out.print("Enter indedx1: ");
        int i1 = sc.nextInt();
        System.out.print("Enter index2: ");
        int i2 = sc.nextInt();
        
        swap(arr, i1, i2);
        
        System.out.println("Array after swap: " + Arrays.toString(arr));
    }
}
