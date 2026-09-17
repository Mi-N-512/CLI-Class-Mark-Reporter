/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prld5121a1check;
//example good for parallel arrays also 
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class PRLD5121A1Check {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
             String[] name = new String[10];
        int[] mark = new int[10];
        int counter = 0;
        int sum = 0;
        double avg = 0;

        Scanner scanner = new Scanner(System.in);

        while (counter < 10) {
            System.out.println("Enter name:");
            name[counter] = scanner.nextLine();
            
            System.out.println("Enter mark:");
            mark[counter] = Integer.parseInt(scanner.nextLine());
            
            while (mark[counter] < 0 || mark[counter] > 100) {
                System.out.println("Invalid entry");
                System.out.println("Enter a valid mark between 0 and 100:");
                mark[counter] = Integer.parseInt(scanner.nextLine());
            }
            
            counter++;
        }
        
        System.out.println("Class report");
        System.out.println();
        System.out.println("Name   MARK ACHIEVED   CATEGORY");
        
        for (counter = 0; counter < 10; counter++) {
            if (mark[counter] < 50) {
                System.out.println(name[counter] + "   " + mark[counter] + "   Fail");
            } else if (mark[counter] >= 75) {
                System.out.println(name[counter] + "   " + mark[counter] + "   Distinction");
            } else {
                System.out.println(name[counter] + "   " + mark[counter] + "   Pass");
            }
        }
        
        for (counter = 0; counter < 10; counter++) {
            sum += mark[counter];
        }
        
        avg = sum / 10.0;
        
        System.out.println();
        System.out.println("AVERAGE CLASS MARK:    " + avg + "%");
        
        int max = 0;
        int positionH = 0;
        String nameMax = "";
        
        for (counter = 0; counter < 10; counter++) {
            if (mark[counter] > max) {
                max = mark[counter];
                positionH = counter;
            }
        }
        
        nameMax = name[positionH];
        high(nameMax);
        
        int min = 100;
        int positionL = 0;
        String nameMin = "";
        
        for (counter = 0; counter < 10; counter++) {
            if (mark[counter] < min) {
                min = mark[counter];
                positionL = counter;
            }
        }
        
        nameMin = name[positionL];
        low(nameMin);
    }
    
    public static void high(String nameHigh) {
        System.out.println("HIGHEST MARK:   " + nameHigh);
    }
    
    public static void low(String nameLow) {
        System.out.println("LOWEST MARK:   " + nameLow);
    }
    }
    

