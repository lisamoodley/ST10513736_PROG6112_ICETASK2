package com.mycompany.icetask2;

public class ICETASK2 {

    public static void main(String[] args) {
        SalesAgent agent1 = new SalesAgent("John Smith", 101, 15000, 12, 1200);
        SalesAgent agent2 = new SalesAgent("Sarah Jones", 102, 14000, 8, 1000);

        agent1.generateQuote();
        System.out.println();
        agent1.printReport();
        System.out.println();
        agent2.generateQuote();
        System.out.println();
        agent2.printReport();
    }
}
