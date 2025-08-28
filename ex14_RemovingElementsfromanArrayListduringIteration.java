package lec6_arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ex14_RemovingElementsfromanArrayListduringIteration 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter the number of elements in the list: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
        {
            System.out.print("Element " + i + ": ");
            int value = sc.nextInt();
            list.add(value);
        }

        for (int i = list.size() - 1; i >= 0; i--) 
        {
            if (list.get(i) > 50) 
            {
                list.remove(i);
            }
        }

        System.out.println("List after removing elements > 50: " + list);
    }
}

