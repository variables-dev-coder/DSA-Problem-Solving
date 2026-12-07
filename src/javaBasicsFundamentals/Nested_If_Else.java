package javaBasicsFundamentals;

public class Nested_If_Else {

    public static void main(String[] args) {

        int age = 18;
        boolean hasVoterId = false;

        if (age >= 18) {

            if (hasVoterId) {
                System.out.println("Eligabe to Vote");
            } else {
                System.out.println("Voter id is required");
            }
        } else {
            System.out.println("Not eligabe to vote");
        }
    }
}
