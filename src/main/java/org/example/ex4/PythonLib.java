package org.example.ex4;

import java.util.Scanner;

public class PythonLib {
private PythonLib(){}
    public static void print(String stringToPrint){
        System.out.println(stringToPrint);
    }

    public static String input(String outputMessage){
        System.out.println(outputMessage);
        Scanner scanner;
        scanner = new Scanner(System.in);
        String inputtedString = scanner.next();
        return inputtedString;
}
// You can write other metods and be sure that the object can't be created.
// This is one of the possibilities that private constructor offers.
}
