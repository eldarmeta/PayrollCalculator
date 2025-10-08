package com.pluralsight;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        try (Scanner keyboard = new Scanner(System.in)) {

            System.out.print("Enter the name of the employee file to process: ");
            String importName = keyboard.nextLine().trim();

            System.out.print("Enter the name of the payroll file to create: ");
            String exportName = keyboard.nextLine().trim();

            boolean csvFormat = !exportName.toLowerCase().endsWith(".json");

            try (BufferedReader in = Files.newBufferedReader(
                    Paths.get("src/main/resources", importName), StandardCharsets.UTF_8);
                 BufferedWriter out = Files.newBufferedWriter(
                         Paths.get("src/main/resources", exportName), StandardCharsets.UTF_8)) {

                String line;
                boolean first = true;

                if (csvFormat) {
                    out.write("id|name|gross pay");
                    out.newLine();
                } else {
                    out.write("[");
                    out.newLine();
                }

                while ((line = in.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    String[] t = line.split("\\|");
                    if (t.length != 4) continue;
                    if (t[0].equalsIgnoreCase("id")) continue;

                    try {
                        int id = Integer.parseInt(t[0].trim());
                        String name = t[1].trim();
                        double hours = Double.parseDouble(t[2].trim());
                        double rate = Double.parseDouble(t[3].trim());

                        Employee emp = new Employee(id, name, hours, rate);

                        if (csvFormat) {
                            out.write(emp.getEmployeeId() + "|" + emp.getName() + "|" +
                                    String.format("%.2f", emp.getGrossPay()));
                            out.newLine();
                        } else {
                            if (!first) {
                                out.write(",");
                                out.newLine();
                            }
                            out.write(String.format(
                                    "{ \"id\": %d, \"name\": \"%s\", \"grossPay\": %.2f }",
                                    emp.getEmployeeId(), emp.getName(), emp.getGrossPay()));
                            first = false;
                        }

                    } catch (NumberFormatException nfe) {
                        System.out.println("Skipping invalid line: " + line);
                    }
                }

                if (!csvFormat) {
                    out.newLine();
                    out.write("]");
                    out.newLine();
                }

                System.out.println("\nPayroll file created successfully: " + exportName);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
