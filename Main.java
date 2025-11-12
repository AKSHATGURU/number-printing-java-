// import java.util.*;

// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int number_of_line = 1;
//         int st = 1;
//         int sp = 2 * n - 2;

//         while (number_of_line <= n) {
//             // print st
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // print spaces
//             for (int i = 0; i < sp; i++) {
//                 System.out.print("  ");
//             }

//             // print st again
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // move to next line
//             System.out.println();

//             if (number_of_line < n) {
//                 st++;
//                 sp = sp - 2;
//             } else if (number_of_line > n) {
//                 st--;
//                 sp = sp *2;
//             }

//             number_of_line++;
//         }

//         sc.close();
//     }
// }

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scn = new Scanner(System.in);
//         int n = scn.nextInt();

//         int number_of_line = 1;
//         int st = 1;
//         int sp = 2 * n - 2;

//         while (number_of_line <= 2 * n - 1) {
//             // print stars
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // print spaces
//             for (int i = 0; i < sp; i++) {
//                 System.out.print("  ");
//             }

//             // print stars again
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             System.out.println(); // move to next line

//             // upper half logic
//             if (number_of_line < n) {
//                 st++;
//                 sp -= 2;
//             } else {
//                 st--;
//                 sp += 2;
//             }

//             number_of_line++;
//         }

//         scn.close();
//     }
// }




// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scn = new Scanner(System.in);
//         int n = scn.nextInt(); // size of rhombus

//         int number_of_line =1;
//         int sp = n-1;
//         int st = 1;

    //     while(number_of_line<=n) {
    //         //space
    //         for(int i=0; i<sp; i++){
    //             System.out.print(" ");
    //         }
    //     }
    // }}

//         for (int i = 1; i <= n; i++) {
//             // print leading spaces
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print("  ");
//             }

//             // print stars and inner spaces
//             for (int j = 1; j <= n; j++) {
//                 if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }

//         scn.close();
//     }
// }
//number printing
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt(); 
        
        int number_of_line = 1;
        int sp = n-1;
        int st = 1;
        while(number_of_line<=n) {
            //print spaces
            for(int i=0; i<sp; i++){
                System.out.print( "  ");
            }

            //print star
           for(int i = 0; i<st; i++){
            System.out.print(number_of_line+"   ");
           }
            //prepare for next line
            System.out.println();
            sp--;
            st++;
            number_of_line++;
        }
    }
}