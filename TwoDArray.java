package Semester_Java;
import java.io.*;

class TwoDArray {
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n;
        System.out.println("Enter length of an array");
        n= Integer.parseInt(br.readLine());
        int [][] a= new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("enter array=");
                a[i][j]= Integer.parseInt(br.readLine());
            }
        }
        System.out.print("\n Given Array");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                System.out.print(" "+a[i][j]);
            }
            System.out.print("\n");
        }
    }
}
