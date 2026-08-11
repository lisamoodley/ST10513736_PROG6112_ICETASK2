
package com.mycompany.icetask2;


public class SalesAgent extends Employee implements IVehicleDealer {
    private int vehiclesSold;
    private double commissionRate;

    public SalesAgent(String name, int employeeId, double baseSalary, int vehiclesSold, double commissionRate) {
        super(name, employeeId, baseSalary);
        this.vehiclesSold = vehiclesSold;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateCommission() {
        return vehiclesSold * commissionRate;
    }

    @Override
    public void generateQuote() {
        System.out.println("Generating vehicle quote for " + name);
    }

    public void printReport() {
        double commission = calculateCommission();
        double totalEarnings = baseSalary + commission;
        System.out.println("========================================");
        System.out.println(" SALES AGENT REPORT");
        System.out.println("========================================");
        System.out.println("Agent Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: R " + baseSalary);
        System.out.println("Vehicles Sold: " + vehiclesSold);
        System.out.println("Commission Earnings: R " + commission);
        System.out.println("Total Earnings: R " + totalEarnings);
        
        if (commission > 10000) {
            System.out.println("Top Seller!");
        }
        System.out.println("========================================");

    }
}
