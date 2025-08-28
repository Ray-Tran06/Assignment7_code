
package lec6_arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ex8_SortandSearch 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
        
        System.out.print("Enter a number to find: ");
        int key = sc.nextInt();
        int x = -1;
        
        for (int i = 0; i < arr.length; i++) 
        {
            if (arr[i] == key)
            {
                x = i;
                break;
            }
        }
        if (x != -1)
        {
            System.out.println("The number " + key + " was found at array " + x);
        }
        else
        {
            System.out.println("The number " + x + "was not found in the array.");
        }
    }
}
