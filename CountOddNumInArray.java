package Semester_Java;
// package Semester_Java;
import java.io.*;
public class CountOddNumInArray {   
    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n;
        System.out.print("\n Enter length of Array");
        n= Integer.parseInt(br.readLine());
        int[] a = new int[n];
        
        for(int i=0;i<n;i++){
            System.out.print("Enter array element=");
            a[i]=Integer.parseInt(br.readLine());
        }
        System.out.print("\n Given Array\n");
        for(int i =0;i<n;i++){
            System.out.print(" "+a[i]);
        }
        int c=0;
        for(int i =0;i<n;i++){
            if(a[i]%2 != 0){
                c=c+1;
            }
        }
        System.out.println("Number of add Number in array is ="+c);
    }
    
}



    

