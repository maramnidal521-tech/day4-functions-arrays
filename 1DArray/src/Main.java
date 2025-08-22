import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[] array= new double[4];
        double sum=0;
        double avg;
       // double min, max;
        double min=array[0];
        double max=array[0];

        System.out.println("Enter elements:");
        for (int i=0; i<4; i++)
        {
            array[i] = sc.nextInt();

            min=array[0];
            max=array[0];
            sum=sum+array[i];
            if (array[i]<min)
                min=array[i];

            if (array[i]>max)
                max=array[i];

        }
        avg=sum/array.length;
        System.out.println("Average is "+avg);
        System.out.println("Min is "+min);
        System.out.println("Max is "+max);

        sc.close();

    }
}