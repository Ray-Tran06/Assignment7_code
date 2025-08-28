package lec6_arrays;

import java.util.Scanner;

public class ex12_CharacterFrequencyArray 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().toLowerCase();

        int[] value = new int[26]; 
        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') 
            { 
                value[c - 'a']++;
            }
        }
        System.out.println("Character frequencies:");
        for (int i = 0; i < 26; i++) 
        {
            if (value[i] > 0) {
                char ch = (char) (i + 'a');
                System.out.println(ch + ": " + value[i]);
            }
        }
    }


}
