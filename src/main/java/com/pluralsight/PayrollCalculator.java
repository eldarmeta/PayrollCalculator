package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollCalculator {
    public static void main(String[] args) {
        try {
            FileReader fileReader = new FileReader("C:\\Users\\abdiv\\OneDrive\\Desktop\\yearup-pluralsight\\workbook-3\\PayrollCalculator\\src\\main\\resources\\employees.csv");
            BufferedReader reader = new BufferedReader(fileReader);

            String line;
                while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("\\|");

                    if (!tokens[0].equalsIgnoreCase("id")) {


                        int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hoursWorked = Double.parseDouble(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                Employee emp = new Employee(id, name, hoursWorked, payRate);

                System.out.printf("%-1d %-1s $%.2f%n",
                        emp.getEmployeeId(),
                        emp.getName(),
                        emp.getGrossPay());
            }
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
