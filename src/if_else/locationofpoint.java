package if_else;

import java.util.Scanner;

public class locationofpoint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the x-coordinate: ");
        int x = sc.nextInt();
        System.out.print("Enter y-coordinate: ");
        int y = sc.nextInt();

        if (x==0 && y==0) System.out.println("Orgin");
        else if (x>=0 && y>=0) {
            if (x==0) System.out.println("Lies y axis");
            else if (y==0) System.out.println("lies x axis");
            else System.out.println("1st quadrant");
        }
        else if (x<=0 && y>=0) {
            if (x==0) System.out.println("Lies y axis");
            else if (y==0) System.out.println("lies x axis");
            else System.out.println("2nd quadrant quadrant");
        }
        else if (x<=0 && y<=0) {
            if (x==0) System.out.println("Lies y axis");
            else if (y==0) System.out.println("lies x axis");
            else System.out.println("3rd quadrant");
        }
        else if (x>=0 && y<=0) {
            if (x==0) System.out.println("Lies y axis");
            else if (y==0) System.out.println("lies x axis");
            else System.out.println("4th quadrant");
        }
        else System.out.println("not valid coordinate");
    }
}
