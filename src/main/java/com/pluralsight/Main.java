package com.pluralsight;
import com.pluralsight.model.Employee;
import java.io.*;

public class Main {
    public static void main(String[] args){
        String line;
        String[] employeeInfo;
        int employeeId;
        String name;
        double hoursWorked;
        double payRate;

        try {
            FileReader fileName = new FileReader("employees.csv");
            BufferedReader bufReader = new BufferedReader(fileName);

            bufReader.readLine();
            while((line = bufReader.readLine())!= null){
                employeeInfo = line.split("\\|");

                employeeId = Integer.parseInt(employeeInfo[0]);
                name = employeeInfo[1];
                hoursWorked = Double.parseDouble(employeeInfo[2]);
                payRate = Double.parseDouble(employeeInfo[3]);
                Employee e = new Employee(employeeId, name, hoursWorked, payRate);

                System.out.printf("%d %s $%.2f %n", e.getEmployeeId(), e.getName(), e.getGrossPay());

            }
        }catch(IOException e){
            System.out.print("Error");
        }
    }
}
