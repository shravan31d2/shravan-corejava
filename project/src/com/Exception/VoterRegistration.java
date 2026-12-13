package com.Exception;


import java.util.Scanner;

// Custom Exceptions
class InvalidVoterIdException extends Exception {
    InvalidVoterIdException(String msg) {
        super(msg);
    }
}

class MinimumAgeException extends Exception {
    MinimumAgeException(String msg) {
        super(msg);
    }
}

// Main Class
class VoterRegistration {

    String voterId;
    String name;
    int age;

    VoterRegistration(String voterId, String name, int age) {
        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    void validate() throws InvalidVoterIdException, MinimumAgeException {

        // Name Null Check
        if (name == null || name.trim().isEmpty()) {
            throw new NullPointerException("Name cannot be null or empty");
        }

        // Voter ID Validation
        if (voterId == null || !voterId.matches("[0-9]{6}")) {
            throw new InvalidVoterIdException("Invalid Voter ID: Must contain exactly 6 digits");
        }

        // Age Validation
        if (age < 18) {
            throw new MinimumAgeException("Age must be 18 or above to vote" );
        }

        System.out.println("Vote Successfully Captured");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Voter ID: ");
            String voterId = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("null")) {
                name = null;
            }

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            VoterRegistration v = new VoterRegistration(voterId, name, age);

            v.validate();

        } catch (InvalidVoterIdException | MinimumAgeException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (NullPointerException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Invalid Input: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
