package es.uclm.esi.iso2.student;

// Álvaro Desdentado Fernández & Marcos Sobrino García-Villaraco

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String student = "Introduce the student's";
        double GPA, distance2Campus, disabilityDegree;
        int familyIncome, nSiblings;

        try{        
            System.out.printf("%s GPA: ", student);
            GPA = sc.nextDouble();

            System.out.printf("%s family income: ", student);
            familyIncome = sc.nextInt();
        
            System.out.printf("%s distance to the campus: ", student);
            distance2Campus = sc.nextDouble();

            System.out.printf("%s number of siblings: ", student);
            nSiblings = sc.nextInt();

            System.out.printf("%s disabilityDegree: ", student);
            disabilityDegree = sc.nextDouble();

            Student s = new Student(GPA, familyIncome, distance2Campus, nSiblings, disabilityDegree);
            System.out.println(s.toString());
        }
        catch(InputMismatchException e){
            System.out.println("Invalid argument!");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        
        sc.close();
    }
}
