package Semester_Java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DivBy7InJaggedArray {

    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n;
        System.out.println("Enter Rows");
        n= Integer.parseInt(br.readLine());
        int a[][] = new int[n][];
        int c;

        for (int i = 0; i < n; i++) 
        {
            System.out.println("enter col = ");
            c= Integer.parseInt(br.readLine());
            a[i] = new int [c];
            for (int j = 0; j < c; j++)
            {
                System.out.println("enter array element=");
                a[i][j] = Integer.parseInt(br.readLine());
            } 
               
        }
        System.out.println("given array");
        for (int i = 0; i < n; i++) 
        {
            c=a[i].length;
            for (int j = 0; j < c; j++)
            {
                System.out.print(" "+a[i][j]);
            }                 
            System.out.println("\n");
        }

        int count =0;
        for (int i = 0; i < n; i++) {
            c=a[i].length;
            for (int j = 0; j < c; j++){
                if(a[i][j]%7 == 0){
                    count = count+1;

                }
            }                 
        }          
            System.out.println("Number of element divisal by 7 is = "+count);     

            
        }

    }
   

