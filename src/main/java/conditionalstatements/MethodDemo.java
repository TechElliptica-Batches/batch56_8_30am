package conditionalstatements;

public class MethodDemo {
    public static void main(String[] args) {

        int principalAmount = 1000;
        int interestRate = 10;
        int years = 1;

        // total interest from these values
        int totalReturnAmount = totalReturnAmount(principalAmount, calculateInterest(principalAmount, interestRate, years));
        System.out.println(totalReturnAmount);

       //   i = 10
       //  j = 10 + 5;

        //Method
    }

    static int totalReturnAmount(int principalAmount, int interest){
            int total = principalAmount + interest;
            return total;
    }
    static int calculateInterest (int principalAmount, int interestRate, int years){
        int interest = (principalAmount * interestRate * years) / 100;
        return interest;
    }


    // Method = services
    // input
    // output

    // method Name = no space.
    // input - parameters
    // output - return type
    // method body



    // add method


}
