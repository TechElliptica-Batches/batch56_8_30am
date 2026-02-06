package day1;

public class DataTypeDemo {
    public static void main(String[] args) {
        String fullName = "Vaibhav Singh";

        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("");
            return;
        }

        String[] parts = fullName.trim().toLowerCase().split("\\s+");

        if (parts.length == 1) {

            String firstLetter = parts[0].substring(0,1).toUpperCase();
            String restString = parts[0].substring(1);;
            String word = firstLetter +restString;
            System.out.println(word);

        } else {

            StringBuilder result = new StringBuilder();
            for (int i = 0; i < parts.length - 1; i++) {
                char initialChar = Character.toUpperCase(parts[i].charAt(0));
                result.append(initialChar+". ");
            }

            String lastWord = parts[parts.length - 1];
            String firstLetter = lastWord.substring(0,1).toUpperCase();
            String restString = lastWord.substring(1);;
            lastWord = firstLetter + restString;
            result.append(lastWord);
            System.out.println(result.toString());

        }
    }
}
