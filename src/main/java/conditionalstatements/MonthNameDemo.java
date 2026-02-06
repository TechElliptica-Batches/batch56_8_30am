package conditionalstatements;

public class MonthNameDemo {
    public static void main(String[] args) {
        int monthNumber = 4;
        String monthName = "";
        if(monthNumber == 1){
                monthName = "jan";
        }else if(monthNumber == 4){
            monthName = "feb";
        }else if(monthNumber == 3){
            monthName = "Mar";
        }else if(monthNumber == 4){
            monthName = "Apr";
        }else if(monthNumber == 5){
            monthName = "May";
        }
        System.out.println(monthNumber + " - " + monthName);

        // Switch case
    }
}
