import java.util.Arrays;
import java.util.Scanner;

public class BasicEx {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

// Arrays Of Objects 

        String[] str= new String[5];
        for(int i=0; i<str.length; i++){
            str[i]= sc.next();

        }

            System.out.println(Arrays.toString(str));

            str[1]="Shrutika";

            System.out.println(Arrays.toString(str));

    }
}
