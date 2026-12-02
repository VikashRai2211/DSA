//  switch & breack

import java.util.Scanner;

public class swich {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);

        int num = sc. nextInt();

        switch (num ) {
            case 1 : System.out.println("stop");
            break;

            case 2: System.out.println("go");
            break;

            case 3: System.out.println("run");
            break;

            default : System.out.println("invailid");
        }
    }
    
}
