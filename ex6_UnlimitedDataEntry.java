package lec6_arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ex6_UnlimitedDataEntry 
{
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        ArrayList<Integer> num = new ArrayList<>();
        int sum = 0;
        System.out.println("Enter the integers (enter -1 to stop)");
      
        while (true) 
        {
            System.out.print("Enter integer: ");
            int n = sc.nextInt();
            
            if (n == -1) 
            {
                break;
            }
            num.add(n);
            
        }
        System.out.println("Numbers entered: " + num);
        System.out.println("The sum is: " + sum);
    }
}
