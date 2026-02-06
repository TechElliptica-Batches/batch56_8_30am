package conditionalstatements;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ATMJourneyDemo {
    static List<StatementEntry> statement = new ArrayList<>();
    public static void main(String[] args) {
     // Display Message
     // options
        int balance = 0;
        welcomeMessage();
        boolean isPersonAvailableOnATM = true;
        while(isPersonAvailableOnATM){
            menuOption();
            int option = getSelectedOption();
            switch (option){
                case 1:
                    System.out.println("Your Current Balance is :  Rs. " + balance + " /-");
                    break;
                case 2:
                    int depositAmount = depositMoney();
                    balance = balance + depositAmount;
                    StatementEntry entry = new StatementEntry();
                    entry.setEntryType("DEPOSIT");
                    entry.setAmount(depositAmount);
                    entry.setTotalAmount(balance);
                    entry.setEntryTime(new Date());
                    statement.add(entry);
                    System.out.println("Your Amount has been deposit successfully! Your current Balance is : Rs. "+balance + " /- ");
                    break;
                case 3 :
                    int withDrawAmount = withDrawMoney();
                    if(withDrawAmount <= balance){
                        balance = balance - withDrawAmount;
                        StatementEntry wentry = new StatementEntry();
                        wentry.setEntryType("WITHDRAW");
                        wentry.setAmount(withDrawAmount);
                        wentry.setTotalAmount(balance);
                        wentry.setEntryTime(new Date());
                        statement.add(wentry);
                        System.out.println("Your Amount successfully withdrawn. Current Balance is :  Rs. " + balance + " /-");
                    }else{
                        System.err.println("Insufficient Funds!");
                    }
                    break;
                case 4 :
                    System.out.println("--- Your Statement");
                        for(StatementEntry stmt : statement){
                            System.out.println(stmt.getEntryType() + "  " + stmt.getAmount() + ", Account Balance : " + stmt.getTotalAmount() + " , [" + stmt.getEntryTime()+ "]");
                        }
                    System.out.println("-------------------");
                    break;
                case 5:
                    isPersonAvailableOnATM = false;
                    break;
                default:
                    System.err.println("Please Enter Valid Option. it should be 1 - 5");
            }
        }
        thankYouMessage();
    }

    static int depositMoney(){
        Scanner   scan = new Scanner(System.in);
        System.out.println("Enter Amount to deposit: ");
        int amount = scan.nextInt();
        return amount;
    }

    static int withDrawMoney(){
        Scanner   scan = new Scanner(System.in);
        System.out.println("Enter Amount to withdraw: ");
        int amount = scan.nextInt();
        return amount;
    }

    static void welcomeMessage(){
        System.out.println("=========================================");
        System.out.println("Welcome to my ATM. Enjoy money transfer.");
        System.out.println("=========================================");
    }

    static void thankYouMessage(){
        System.out.println("=========================================");
        System.out.println("Thanks for visiting this ATM.");
        System.out.println("=========================================");
    }

    static void menuOption(){
        System.out.println("==================================");
        System.out.println("Press 1 - for check your balance");
        System.out.println("Press 2 - for deposit money");
        System.out.println("Press 3 - for withdraw money");
        System.out.println("Press 4 - to see Your statement");
        System.out.println("Press 5 - Exit");
        System.out.println("==================================");
    }

    static int getSelectedOption(){
        Scanner   scan = new Scanner(System.in);
        System.out.println("Enter your Option: ");
        int option = scan.nextInt();
        return option;
    }
}


class StatementEntry{
    private String entryType;
    private int amount;
    private int totalAmount;
    private Date entryTime;

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }
}