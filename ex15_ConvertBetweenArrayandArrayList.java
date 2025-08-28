package lec6_arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class ex15_ConvertBetweenArrayandArrayList
{
    public static ArrayList<String> arrayToArrayList(String[] arr) 
    {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) 
        {       
            list.add(s);             
        }
        return list;
    }

    public static String[] arrayListToArray(ArrayList<String> list) 
    {
        String[] arr = new String[list.size()];   
        for (int i = 0; i < list.size(); i++)
        {
            arr[i] = list.get(i);                
        }
        return arr;
    }

    public static void main(String[] args) 
    {
        
        String[] arr1 = {"Ann", "Bob"};
        ArrayList<String> list1 = arrayToArrayList(arr1);
        System.out.println("ArrayList: " + list1);

        ArrayList<String> list2 = new ArrayList<>(Arrays.asList("Charles", "David"));
        String[] arr2 = arrayListToArray(list2);
        System.out.println("Array: " + Arrays.toString(arr2));
    }
}


