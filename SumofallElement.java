package Semester_Java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumofallElement {
    public static void main(String[] args) throws IOException
     {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        int n;
        System.out.print("\n Enter length  of array =");
        n= Integer.parseInt(br.readLine());
        int []a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter array element=");
            a[i] = Integer.parseInt(br.readLine());            
        }
        int s =0 ;
        for (int i = 0; i < n; i++){
            s=s+a[i];
        }
        System.out.print("\n Given array is ----");
        for (int i = 0; i < n; i++){
            System.out.println(" "+a[i]);
        }

        System.out.println("\nThe sum of element is ="+s);
    }
    
}
