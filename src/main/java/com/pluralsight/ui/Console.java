package com.pluralsight.ui;
import java.util.*;
public class Console {
    static Scanner scanner = new Scanner(System.in);

    public static String promptForString(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
