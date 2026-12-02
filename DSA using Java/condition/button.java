// elseif 

import java.util.Scanner;

public class button {

    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);

        int button = sc.nextInt();

        if(button == 1) {
            System.out.println ("hello");

        }
        else if (button == 2) {
            System.out.println("good morning");

        }
        else if (button == 3) {
            System.out.println("good night");
        }
        else {
            System.out.println("invalid");
        }
    }
    
}
