import java.util.Scanner;

public class CollegeFinder {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean isRunning = true;

        System.out.println("CollegeFinder PROGRAM");

        String[][] collegeData = CollegeFinder_Database.matrix;

        while (isRunning) {
            System.out.println("What would you like to do (type in a number)?\n" +
                    "1.  Find a college by major\n" +
                    "2.  Find a college by country\n" +
                    "3.  Exit program\n");
            String choice = scanner.nextLine();
            int choiceInt = Integer.parseInt(choice);

            if (choiceInt == 1) {
                findByMajor(collegeData);
            } else if (choiceInt == 2) {
                findByCountry(collegeData);
            } else if (choiceInt == 3) {
                System.out.println("Thank you and goodbye!");
                scanner.close();
                System.exit(0);
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private static void findByMajor(String[][] collegeData) {

        //Scanner scanner = new Scanner(System.in);

        System.out.println("Pick your major:\n" +
                "1. Mathematics\n" +
                "2. Music\n" +
                "3. Biology\n" +
                "4. Engineering\n" +
                "5. Computer Science\n" +
                "6. Environmental Science\n" +
                "7. Agricultural Science\n" +
                "8. Business\n" +
                "9. Aerospace\n" +
                "10. Psychology\n" +
                "11. Architecture\n" +
                "12. Economics\n" +
                "13. Social Science\n" +
                "14. Law\n" +
                "15. History\n" +
                "16. Philosophy\n" +
                "17. Political Science\n" +
                "18. Accounting\n" +
                "19. Physics\n" +
                "20. Veterinary Science\n" +
                "21. Medicine");
        System.out.print("What is your major? (type the full name -- not number): ");
        String inputMajor = scanner.nextLine();

        //scanner.close();

        System.out.println(inputMajor);

        boolean found = false;
        int numberOfMatchesFound = 0;
        for (String[] college : collegeData) {
            if (college[0] != null) { // Ensure the row is initialized
                // Check intended majors (columns 5 to 8)
                for (int i = 5; i <= 8; i++) {
                    if (college[i] != null && college[i].equalsIgnoreCase(inputMajor)) {
                        System.out.println("--------------------------");
                        System.out.println("College Found: " + college[0]);
                        System.out.println("Type: " + college[1]);
                        System.out.println("City: " + college[2]);
                        System.out.println("State/Province: " + college[3]);
                        System.out.println("Country: " + college[4]);
                        System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                        numberOfMatchesFound++;
                        found = true;
                        break; // No need to check other intended majors for this college
                    }
                }
            }
        }
        System.out.println("--------------------------");
        System.out.println("Total number of colleges found: " + numberOfMatchesFound);
        // If no match is found
        if (!found) {
            System.out.println("No college found with the major: " + inputMajor + ". Please reload and try again.");
        }
    }

    private static void findByCountry(String[][] collegeData) {

        //Declare variables
        int numberOfMatchesFound = 0;
        Boolean found = false;

        //Scanner scanner = new Scanner(System.in);

        //Input choice of country
        System.out.println("Please choose one of the following countries to find a college (type the full name -- not number):\n" +
                "1. United States\n" +
                "2. Canada\n" +
                "3. United Kingdom\n" +
                "4. Australia\n" +
                "5. China\n" +
                "6. Switzerland\n" +
                "7. Singapore\n" +
                "8. Japan\n" +
                "9. India\n" +
                "10. South Korea\n" +
                "11. Belgium\n" +
                "12. New Zealand\n" +
                "13. Finland\n" +
                "14. Denmark\n" +
                "15. Norway\n" +
                "16. Spain\n" +
                "17. Argentina\n" +
                "18. Austria\n" +
                "19. Estonia\n +" +
                "20. Chile\n" +
                "21. Colombia\n" +
                "22. Kenya\n" +
                "23. Egypt\n" +
                "24. Nigeria\n" +
                "25. Israel\n" +
                "26. Malaysia\n" +
                "27. Bangladesh");
        System.out.print("What is your country of choice?: ");
        String inputCountry = scanner.nextLine();

        if (inputCountry.equals("1") || inputCountry.equalsIgnoreCase("United States")) {
            System.out.println("Choose a US state.");
            String inputState = scanner.nextLine();

            for (String[] college : collegeData) {
                if (college[0] != null) { // Ensure the row is initialized
                    for (int i = 3; i <= 3; i++) {
                        // Check the state (row 3)
                        if (college[3] != null && college[3].equalsIgnoreCase(inputState)) {
                            System.out.println("--------------------------");
                            System.out.println("College Found: " + college[0]);
                            System.out.println("Type: " + college[1]);
                            System.out.println("City: " + college[2]);
                            System.out.println("State/Province: " + college[3]);
                            System.out.println("Country: " + college[4]);
                            System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                            numberOfMatchesFound++;
                            found = true;
                            break;
                        }
                    }
                }
            }

            if (!found) { // If no college is found matching the specifications
                System.out.println("No college found within that state: " + inputState + ". Please reload and try again.");
            } else {

                System.out.println("*********************************************");
                System.out.println("Here are some other colleges that are nearby.");

                String nearbyState1 = "";
                String nearbyState2 = "";
                String nearbyState3 = "";
                String nearbyState4 = "";

                if (inputState.equals("Alabama")) {
                    nearbyState1 = "Mississippi";
                    nearbyState2 = "Georgia";
                    nearbyState3 = "Florida";
                    nearbyState4 = "Tennessee";
                } else if (inputState.equals("Alaska")) {
                    nearbyState1 = "Washington";
                    nearbyState2 = "Oregon";
                    nearbyState3 = "Hawaii";
                    nearbyState4 = "California";
                } else if (inputState.equals("Arizona")) {
                    nearbyState1 = "New Mexico";
                    nearbyState2 = "California";
                    nearbyState3 = "Nevada";
                    nearbyState4 = "Utah";
                } else if (inputState.equals("Arkansas")) {
                    nearbyState1 = "Louisiana";
                    nearbyState2 = "Mississippi";
                    nearbyState3 = "Missouri";
                    nearbyState4 = "Texas";
                } else if (inputState.equals("California")) {
                    nearbyState1 = "Oregon";
                    nearbyState2 = "Nevada";
                    nearbyState3 = "Arizona";
                    nearbyState4 = "Hawaii";
                } else if (inputState.equals("Colorado")) {
                    nearbyState1 = "Utah";
                    nearbyState2 = "Wyoming";
                    nearbyState3 = "Nebraska";
                    nearbyState4 = "Kansas";
                } else if (inputState.equals("Connecticut")) {
                    nearbyState1 = "New York";
                    nearbyState2 = "Massachusetts";
                    nearbyState3 = "Rhode Island";
                    nearbyState4 = "New Jersey";
                } else if (inputState.equals("Delaware")) {
                    nearbyState1 = "Maryland";
                    nearbyState2 = "Pennsylvania";
                    nearbyState3 = "New Jersey";
                    nearbyState4 = "Virginia";
                } else if (inputState.equals("Florida")) {
                    nearbyState1 = "Georgia";
                    nearbyState2 = "Alabama";
                    nearbyState3 = "South Carolina";
                    nearbyState4 = "Mississippi";
                } else if (inputState.equals("Georgia")) {
                    nearbyState1 = "Alabama";
                    nearbyState2 = "Florida";
                    nearbyState3 = "South Carolina";
                    nearbyState4 = "Tennessee";
                } else if (inputState.equals("Hawaii")) {
                    nearbyState1 = "California";
                    nearbyState2 = "Alaska";
                    nearbyState3 = "Washington";
                    nearbyState4 = "Oregon";
                } else if (inputState.equals("Idaho")) {
                    nearbyState1 = "Montana";
                    nearbyState2 = "Wyoming";
                    nearbyState3 = "Utah";
                    nearbyState4 = "Washington";
                } else if (inputState.equals("Illinois")) {
                    nearbyState1 = "Indiana";
                    nearbyState2 = "Missouri";
                    nearbyState3 = "Iowa";
                    nearbyState4 = "Wisconsin";
                } else if (inputState.equals("Indiana")) {
                    nearbyState1 = "Illinois";
                    nearbyState2 = "Ohio";
                    nearbyState3 = "Kentucky";
                    nearbyState4 = "Michigan";
                } else if (inputState.equals("Iowa")) {
                    nearbyState1 = "Minnesota";
                    nearbyState2 = "Wisconsin";
                    nearbyState3 = "Illinois";
                    nearbyState4 = "Missouri";
                } else if (inputState.equals("Kansas")) {
                    nearbyState1 = "Nebraska";
                    nearbyState2 = "Missouri";
                    nearbyState3 = "Oklahoma";
                    nearbyState4 = "Colorado";
                } else if (inputState.equals("Kentucky")) {
                    nearbyState1 = "Tennessee";
                    nearbyState2 = "Indiana";
                    nearbyState3 = "Ohio";
                    nearbyState4 = "West Virginia";
                } else if (inputState.equals("Louisiana")) {
                    nearbyState1 = "Mississippi";
                    nearbyState2 = "Texas";
                    nearbyState3 = "Arkansas";
                    nearbyState4 = "Alabama";
                } else if (inputState.equals("Maine")) {
                    nearbyState1 = "New Hampshire";
                    nearbyState2 = "Massachusetts";
                    nearbyState3 = "Vermont";
                    nearbyState4 = "New York";
                } else if (inputState.equals("Maryland")) {
                    nearbyState1 = "Delaware";
                    nearbyState2 = "Pennsylvania";
                    nearbyState3 = "Virginia";
                    nearbyState4 = "West Virginia";
                } else if (inputState.equals("Massachusetts")) {
                    nearbyState1 = "Rhode Island";
                    nearbyState2 = "Connecticut";
                    nearbyState3 = "New Hampshire";
                    nearbyState4 = "Vermont";
                } else if (inputState.equals("Michigan")) {
                    nearbyState1 = "Ohio";
                    nearbyState2 = "Indiana";
                    nearbyState3 = "Wisconsin";
                    nearbyState4 = "Illinois";
                } else if (inputState.equals("Minnesota")) {
                    nearbyState1 = "Wisconsin";
                    nearbyState2 = "Iowa";
                    nearbyState3 = "North Dakota";
                    nearbyState4 = "South Dakota";
                } else if (inputState.equals("Mississippi")) {
                    nearbyState1 = "Louisiana";
                    nearbyState2 = "Alabama";
                    nearbyState3 = "Arkansas";
                    nearbyState4 = "Tennessee";
                } else if (inputState.equals("Missouri")) {
                    nearbyState1 = "Illinois";
                    nearbyState2 = "Kansas";
                    nearbyState3 = "Arkansas";
                    nearbyState4 = "Iowa";
                } else if (inputState.equals("Montana")) {
                    nearbyState1 = "Idaho";
                    nearbyState2 = "Wyoming";
                    nearbyState3 = "North Dakota";
                    nearbyState4 = "South Dakota";
                } else if (inputState.equals("Nebraska")) {
                    nearbyState1 = "Kansas";
                    nearbyState2 = "South Dakota";
                    nearbyState3 = "Iowa";
                    nearbyState4 = "Colorado";
                } else if (inputState.equals("Nevada")) {
                    nearbyState1 = "California";
                    nearbyState2 = "Arizona";
                    nearbyState3 = "Utah";
                    nearbyState4 = "Oregon";
                } else if (inputState.equals("New Hampshire")) {
                    nearbyState1 = "Maine";
                    nearbyState2 = "Massachusetts";
                    nearbyState3 = "Vermont";
                    nearbyState4 = "New York";
                } else if (inputState.equals("New Jersey")) {
                    nearbyState1 = "New York";
                    nearbyState2 = "Pennsylvania";
                    nearbyState3 = "Delaware";
                    nearbyState4 = "Connecticut";
                } else if (inputState.equals("New Mexico")) {
                    nearbyState1 = "Arizona";
                    nearbyState2 = "Texas";
                    nearbyState3 = "Colorado";
                    nearbyState4 = "Oklahoma";
                } else if (inputState.equals("New York")) {
                    nearbyState1 = "New Jersey";
                    nearbyState2 = "Connecticut";
                    nearbyState3 = "Pennsylvania";
                    nearbyState4 = "Massachusetts";
                } else if (inputState.equals("North Carolina")) {
                    nearbyState1 = "South Carolina";
                    nearbyState2 = "Virginia";
                    nearbyState3 = "Georgia";
                    nearbyState4 = "Tennessee";
                } else if (inputState.equals("North Dakota")) {
                    nearbyState1 = "South Dakota";
                    nearbyState2 = "Minnesota";
                    nearbyState3 = "Montana";
                    nearbyState4 = "Nebraska";
                } else if (inputState.equals("Ohio")) {
                    nearbyState1 = "Indiana";
                    nearbyState2 = "Pennsylvania";
                    nearbyState3 = "Michigan";
                    nearbyState4 = "Kentucky";
                } else if (inputState.equals("Oklahoma")) {
                    nearbyState1 = "Texas";
                    nearbyState2 = "Kansas";
                    nearbyState3 = "Arkansas";
                    nearbyState4 = "Missouri";
                } else if (inputState.equals("Oregon")) {
                    nearbyState1 = "Washington";
                    nearbyState2 = "California";
                    nearbyState3 = "Idaho";
                    nearbyState4 = "Nevada";
                } else if (inputState.equals("Pennsylvania")) {
                    nearbyState1 = "New Jersey";
                    nearbyState2 = "New York";
                    nearbyState3 = "Ohio";
                    nearbyState4 = "Maryland";
                } else if (inputState.equals("Rhode Island")) {
                    nearbyState1 = "Massachusetts";
                    nearbyState2 = "Connecticut";
                    nearbyState3 = "New York";
                    nearbyState4 = "New Hampshire";
                } else if (inputState.equals("South Carolina")) {
                    nearbyState1 = "Georgia";
                    nearbyState2 = "North Carolina";
                    nearbyState3 = "Florida";
                    nearbyState4 = "Tennessee";
                } else if (inputState.equals("South Dakota")) {
                    nearbyState1 = "North Dakota";
                    nearbyState2 = "Nebraska";
                    nearbyState3 = "Minnesota";
                    nearbyState4 = "Wyoming";
                } else if (inputState.equals("Tennessee")) {
                    nearbyState1 = "Kentucky";
                    nearbyState2 = "Georgia";
                    nearbyState3 = "Alabama";
                    nearbyState4 = "Mississippi";
                } else if (inputState.equals("Texas")) {
                    nearbyState1 = "Oklahoma";
                    nearbyState2 = "Louisiana";
                    nearbyState3 = "New Mexico";
                    nearbyState4 = "Arkansas";
                }

                for (String[] college : collegeData) {
                    if (college[0] != null) { // Ensure the row is initialized
                        for (int i = 3; i <= 3; i++) {
                            // Check the state (row 3)
                            if (college[3] != null && college[3].equalsIgnoreCase(nearbyState1)) {
                                System.out.println("--------------------------");
                                System.out.println("College Found: " + college[0]);
                                System.out.println("Type: " + college[1]);
                                System.out.println("City: " + college[2]);
                                System.out.println("State/Province: " + college[3]);
                                System.out.println("Country: " + college[4]);
                                System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                                numberOfMatchesFound++;
                                found = true;
                                break;
                            }
                        }
                    }
                }

                for (String[] college : collegeData) {
                    if (college[0] != null) { // Ensure the row is initialized
                        for (int i = 3; i <= 3; i++) {
                            // Check the state (row 3)
                            if (college[3] != null && college[3].equalsIgnoreCase(nearbyState2)) {
                                System.out.println("--------------------------");
                                System.out.println("College Found: " + college[0]);
                                System.out.println("Type: " + college[1]);
                                System.out.println("City: " + college[2]);
                                System.out.println("State/Province: " + college[3]);
                                System.out.println("Country: " + college[4]);
                                System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                                numberOfMatchesFound++;
                                found = true;
                                break;
                            }
                        }
                    }
                }

                for (String[] college : collegeData) {
                    if (college[0] != null) { // Ensure the row is initialized
                        for (int i = 3; i <= 3; i++) {
                            // Check the state (row 3)
                            if (college[3] != null && college[3].equalsIgnoreCase(nearbyState3)) {
                                System.out.println("--------------------------");
                                System.out.println("College Found: " + college[0]);
                                System.out.println("Type: " + college[1]);
                                System.out.println("City: " + college[2]);
                                System.out.println("State/Province: " + college[3]);
                                System.out.println("Country: " + college[4]);
                                System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                                numberOfMatchesFound++;
                                found = true;
                                break;
                            }
                        }
                    }
                }

                for (String[] college : collegeData) {
                    if (college[0] != null) { // Ensure the row is initialized
                        for (int i = 3; i <= 3; i++) {
                            // Check the state (row 3)
                            if (college[3] != null && college[3].equalsIgnoreCase(nearbyState4)) {
                                System.out.println("--------------------------");
                                System.out.println("College Found: " + college[0]);
                                System.out.println("Type: " + college[1]);
                                System.out.println("City: " + college[2]);
                                System.out.println("State/Province: " + college[3]);
                                System.out.println("Country: " + college[4]);
                                System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                                numberOfMatchesFound++;
                                found = true;
                                break;
                            }
                        }
                    }
                }

            }

        }
        else {

                    System.out.println(inputCountry);

                    for (String[] college : collegeData) {
                        if (college[0] != null) { // Ensure the row is initialized
                            for (int i = 4; i <= 4; i++) {
                                // Check the country (row 4)
                                if (college[4] != null && college[4].equalsIgnoreCase(inputCountry)) {
                                    System.out.println("--------------------------");
                                    System.out.println("College Found: " + college[0]);
                                    System.out.println("Type: " + college[1]);
                                    System.out.println("City: " + college[2]);
                                    System.out.println("State/Province: " + college[3]);
                                    System.out.println("Country: " + college[4]);
                                    System.out.println("Tuition Fee (out-of-state, estimated [does not include living costs, books, etc]: " + college[9]);
                                    numberOfMatchesFound++;
                                    found = true;
                                    break; // No need to check other intended majors for this college
                                }
                            }
                        }
                    }

                }

                if (!found) { // If no college is found matching the specifications
                    System.out.println("No college found within that country: " + inputCountry + ". Please reload and try again.");
                }
                System.out.println("--------------------------");
                System.out.println("Total number of colleges found: " + numberOfMatchesFound);
            }


            }