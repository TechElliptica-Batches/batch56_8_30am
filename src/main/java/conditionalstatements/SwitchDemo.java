package conditionalstatements;

public class SwitchDemo {
    public static void main(String[] args) {
        // If else , == , >=,  <=
        // switch case , ==

        int monthNumber = 3;
        String monthName = "";
        switch (monthNumber){
            case 1:
                monthName = "January";
                break;
            case 2:
                monthName = "Feb";
                break;
            case 3:
                monthName = "Mar";
                break;
            default:
                monthName = "Not found";
                break;
        }

        System.out.println(monthNumber + " -> " + monthName);



    }
}
