package Practicequestions;

public class Stringpalindrom {

    public static void main(String[] args) {

        String val = "madam";
        String rev = "";   // to store reversed string

        // Reverse the string
        for (int i = val.length() - 1; i >= 0; i--) {
            rev = rev + val.charAt(i);
        }

        // Compare original and reversed string
        if (val.equals(rev)) {
            System.out.println("The string is a palindrome");
        } else {
            System.out.println("The string is NOT a palindrome");
        }
    }
}
