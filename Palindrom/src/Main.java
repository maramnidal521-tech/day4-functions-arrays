import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Insert a string to check:");
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine();
        String neww="";
        for (int i= str.length()-1; i>=0; i--)
        {
            neww+=str.charAt(i);
        }

        System.out.println("Original string is: "+str);
        System.out.println("Reversed string is: "+neww);

        if(neww.equals(str))
            System.out.println("String is Palindrome");
        else
            System.out.println("String is not Palindrome");

        sc.close();

    }
}