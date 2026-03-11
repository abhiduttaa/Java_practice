package Semester_Java;
import java.io.*;

public class CountPrimeNum {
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
        for(int i = 0; i < n; i++) {

            int num = a[i];
            int flag = 0;

            if(num <= 1)
                flag = 1;

            for(int j = 2; j <= num/2; j++) {
                if(num % j == 0) {
                    flag = 1;
                    break;
                }
            }

            if(flag == 0)
                c=c+1;
        }

        System.out.println("Number of prime numbers in array = " + c);
    
    }
    
}



    

