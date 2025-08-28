package lec6_arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ex7_RemoveDuplicateElements 
{
     public static ArrayList<Integer> removeDup(ArrayList<Integer> list) 
     {
        ArrayList<Integer> temp = new ArrayList<>();
        
        for (int i = 0; i < list.size(); i++) 
        {
            if (!temp.contains(list.get(i))) 
            {
                temp.add(list.get(i));
            }
        }
        return temp;
    }

    public static void main(String[] args)
    {
        ArrayList<Integer> number = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter array: ");
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Arr[" + i + "]: ");
            int arr = sc.nextInt();
            number.add(arr);
        }

        System.out.println("Original list: " + number);

        ArrayList<Integer> unique = removeDup(number);

        System.out.println("List without duplicates: " + unique);
    }
}
