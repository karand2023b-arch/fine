package com.demo;

import java.net.ServerSocket;

public class EmployeeApp {

    public static String checkSalary(int salary) {
        if (salary < 0) return "Invalid";
        if (salary < 30000) return "Low";
        return "Good";
    }

    public static void main(String[] args) throws Exception {

        System.out.println("Salary Status: " + checkSalary(40000));

        // 🔥 IMPORTANT → open port 8080 (for probes)
        ServerSocket server = new ServerSocket(9090);

        System.out.println("Application started on port 8080...");

        // 🔥 keep container alive
        while (true) {
            server.accept();
        }
    }
}