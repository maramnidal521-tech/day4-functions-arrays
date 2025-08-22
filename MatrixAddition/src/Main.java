import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double [][]array1 =new double[2][3];
        double [][]array2 =new double[2][3];
        double [][]sum= new double[2][3];

        System.out.println("Enter elements of array1:");
        for (int i=0; i<array1.length; i++)
        {
            for (int j=0; j<array1[0].length; j++)
            {
                array1[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Enter elements of array2:");
        for (int i=0; i<array2.length; i++)
        {
            for (int j=0; j<array2[0].length; j++)
            {
                array2[i][j] = sc.nextDouble();
            }
        }

        for (int i=0; i<sum.length; i++)
        {
            for (int j=0; j<sum[0].length; j++)
            {
                sum[i][j] =array1[i][j]+ array2[i][j];
            }
        }

        System.out.println("Final result is: ");
        for (int i=0; i<sum.length; i++)
        {
            for (int j=0; j<sum[0].length; j++)
            {
                System.out.print(sum[i][j]+ " ");
            }
        }

        sc.close();

    }
}