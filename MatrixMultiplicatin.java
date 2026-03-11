package Semester_Java;
import java.io.*;

public class MatrixMultiplicatin {
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int r1,c1,r2,c2;
        System.out.println("Enter row of 1st matrix");
        r1= Integer.parseInt(br.readLine());
        System.out.println("Enter col of 1st matrix");
        c1= Integer.parseInt(br.readLine());
        int [][] a= new int[r1][c1];

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print("enter array=");
                a[i][j]= Integer.parseInt(br.readLine());
            }
        }



        System.out.println("Enter row of 2nd matrix");
        r2= Integer.parseInt(br.readLine());
        System.out.println("Enter col of 2nd matrix");
        c2= Integer.parseInt(br.readLine());
        int [][] b= new int[r2][c2];

        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print("enter array=");
                b[i][j]= Integer.parseInt(br.readLine());
            }
        }
        System.out.print("\n Given Array");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(" "+a[i][j]);
            }
            System.out.print("\n");
        }

        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(" "+b[i][j]);
            }
            System.out.print("\n");
        }
        if (c1 == r2)
        {
        int z[][] = new int[r1][c2];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                z[i][j] = 0;
                for (int k = 0; k < c1; k++) {
                    z[i][j] = z[i][j] +(a[i][k] * b[k][j]);
                }                
            }
            
        }
        
        System.out.println("\nMultiplication Result:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(z[i][j] + " ");
            }
            System.out.println();
        }
       
    }
    else{
        System.out.println("NOT possible");
    }
    }
}

        

