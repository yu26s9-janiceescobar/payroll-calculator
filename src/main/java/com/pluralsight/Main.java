package com.pluralsight;
import com.pluralsight.model.Employee;
import java.io.*;
import com.pluralsight.ui.Console;
public class Main {
    public static void main(String[] args){
        String line;
        String[] employeeInfo;

        String fileName = Console.promptForString("Enter the name of the file employee file to process: ");
        String newFileName = Console.promptForString("Enter the name of the payroll file to create: ");


        try {
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufReader = new BufferedReader(fileReader);

            FileWriter fileWriter = new FileWriter(newFileName);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);
            bufWriter.write("id|name|gross pay");
            bufWriter.newLine();


            bufReader.readLine();
            while((line = bufReader.readLine())!= null){
                employeeInfo = line.split("\\|");

                int employeeId = Integer.parseInt(employeeInfo[0]);
                String name = employeeInfo[1];
                double hoursWorked = Double.parseDouble(employeeInfo[2]);
                double payRate = Double.parseDouble(employeeInfo[3]);
                Employee e = new Employee(employeeId, name, hoursWorked, payRate);
                bufWriter.write(e.toString());
                bufWriter.newLine();

            }
            bufReader.close();
            bufWriter.close();
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
