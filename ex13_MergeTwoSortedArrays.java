package lec6_arrays;

import java.util.Scanner;

public class ex13_MergeTwoSortedArrays 
{

    public static int[] merge(int[] arr1, int[] arr2) 
    {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] result = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) 
        {
            if (arr1[i] <= arr2[j]) 
            {
                result[k++] = arr1[i++];
            } 
            else 
            {
                result[k++] = arr2[j++];
            }
        }
        while (i < n1) 
        {
            result[k++] = arr1[i++];
        }
        while (j < n2) 
        {
            result[k++] = arr2[j++];
        }

        return result;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array 1: ");
        int n1 = sc.nextInt();
        int[] a1 = new int[n1];
        for (int i = 0; i < n1; i++) 
        {
            System.out.print("A1[" + i + "]: ");
            a1[i] = sc.nextInt();
        }

        System.out.print("Enter size of array 2: ");
        int n2 = sc.nextInt();
        int[] a2 = new int[n2];
        for (int i = 0; i < n2; i++) 
        {
            System.out.print("A2[" + i + "]: ");
            a2[i] = sc.nextInt();
        }

        int[] merged = merge(a1, a2);

        System.out.print("Merged array: ");
        for (int x : merged) 
        {
            System.out.print(x + " ");
        }
    }
}
