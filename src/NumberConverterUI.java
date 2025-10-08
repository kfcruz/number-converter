/*  NumberConverterUI.java

    Purpose: The NumberConverterUI program is a program that acts as an interface between the user and 
        NumberConverter class. This class contains methods related to menus/interfacing.

    Input(s): N/A
    Output(s): N/A
*/
import java.util.Scanner;

public class NumberConverterUI {
    // Instance variables
    private Scanner sc;
    private boolean isRunning;

    // Default constructor
    public NumberConverterUI() { 
        this.sc = new Scanner(System.in);
        this.isRunning = true; 
    }

    /*  Method Name: getIsRunning
        Description: The method returns the boolean value of the running variable.

        @returns boolean
    */
    public boolean getIsRunning() {
        return isRunning;
    }

    /*  Method Name: setRunning
        Description: The method sets the boolean value of the running variable.

        @returns N/A
    */
    public void setRunning(boolean isRunning) {
        this.isRunning = isRunning;
    }

    /*  Method Name: displayTitle
        Description: The method displays the title of the menu.

        @returns N/A
    */
    public void displayTitle() {
        System.out.printf("[Kevin's Handy-Dandy Number Converter]\n\n");
    }

    /*  Method Name: displayNamePrompt
        Description: The method displays and processes the user's name in various types of values.

        @returns N/A
    */
    public void displayNamePrompt() {
        // Prompt user for full name
        System.out.printf("Please enter your full name: ");
        String nameInput = sc.nextLine();

        // Add all letters of name to ASCII decimal value total
        int nameValue = 0;
        for(int i = 0; i < nameInput.length(); i++) {
            nameValue = nameValue + nameInput.charAt(i);
        }

        // Convert name from decimal into String format to pass into NumberConverter methods
        String nameValueAsInput = Integer.toString(nameValue);

        // Print the results
        System.out.printf("[Number Values For ASCII Decimal Sum -- %s]\n%-12s %d\n%-12s %s\n%-12s %s\n%-12s %s\n\n", 
            nameInput,
            "Decimal", nameValue, 
            "Binary", NumberConverter.convertDecimalToBinary(nameValueAsInput), 
            "Octal", NumberConverter.convertDecimalToOctal(nameValueAsInput),
            "Hexadecimal", NumberConverter.convertDecimalToHexadecimal(nameValueAsInput));
    }

    /*  Method Name: displayMenu
        Description: The method displays the menu choices and processes each choice.

        @returns N/A
    */
    public void displayMenu() {
        // Run program until user prompts to exit
        while(this.getIsRunning()) {
            System.out.printf("[Main Menu]\n(1) Convert a number\n(2) Exit\n" + 
                "Please select an option: ");
            String choiceInput = sc.nextLine();
            this.processMenuChoice(choiceInput);
        }
    }

    /*  Method Name: processMenuChoice
        Description: The method processes the user's choice from the main menu.

        @returns N/A
    */
    public void processMenuChoice(String input) {
        // Display and prompt user to select an option
        if(input.length() == 1) {
            // Choices
            switch(input.charAt(0)) {
                case '1':
                    // Processing option 1: Conversion menu
                    this.displayConvertOptions();
                    break;
                case '2':
                    // Processing option 2: Quitting the program
                    System.out.printf("\n[Exiting program...]\n");
                    this.setRunning(false);
                    sc.close();
                    break;
                    // Display error if entering an invalid option
                default: 
                    System.out.printf("Error: Invalid input. Try again.\n\n");
                    break;
            }
        }
        // Display error if entering an invalid option
        else {
            System.out.printf("Error: Invalid input. Try again.\n\n");
        }
    }

    /*  Method Name: displayConvertOptions
        Description: The method displays the conversion options and prompts the user to enter a numeric
            value for the given option.

        @returns N/A
    */
    public void displayConvertOptions() {
        // Display and prompt user to select an option
        System.out.printf("\n[Converting A Number]\n(1) Decimal\n" + "(2) Binary\n" + "(3) Octal\n" + "(4) Hexadecimal\n" +
            "Please select an option: ");
        String convertOptionsChoice = sc.nextLine();
        String numberValue;
        // Process the user's choice input
        if(convertOptionsChoice.length() == 1) {
            switch(convertOptionsChoice.charAt(0)) {
                // Cases
                case '1':
                    // Prompt user to enter a number value in Decimal format
                    System.out.printf("Please enter the number value to be converted: ");
                    numberValue = sc.nextLine();
                    if(NumberConverter.isDecimal(numberValue)) {
                        System.out.printf("\n[Number Values For Decimal -- %s]\n%-12s %s\n%-12s %s\n%-12s %s\n%-12s %s\n\n", 
                        numberValue,
                        "Decimal", numberValue, 
                        "Binary", NumberConverter.convertDecimalToBinary(numberValue), 
                        "Octal", NumberConverter.convertDecimalToOctal(numberValue),
                        "Hexadecimal", NumberConverter.convertDecimalToHexadecimal(numberValue));   
                    }
                    else { System.out.printf("Error: Invalid format. Try again.\n\n"); }
                    break;
                case '2':
                    // Prompt user to enter a number value in Binary format
                    System.out.printf("Please enter the number value to be converted: ");
                    numberValue = sc.nextLine();
                    if(NumberConverter.isBinary(numberValue)) {
                        System.out.printf("\n[Number Values For Binary -- %s]\n%-12s %s\n%-12s %s\n%-12s %s\n%-12s %s\n\n", 
                        numberValue,
                        "Decimal", NumberConverter.convertBinaryToDecimal(numberValue), 
                        "Binary", numberValue, 
                        "Octal", NumberConverter.convertDecimalToOctal(NumberConverter.convertBinaryToDecimal(numberValue)),
                        "Hexadecimal", NumberConverter.convertDecimalToHexadecimal(NumberConverter.convertBinaryToDecimal(numberValue)));   
                    }
                    else { System.out.printf("Error: Invalid format. Try again.\n\n"); }
                    break;
                case '3':
                    // Prompt user to enter a number value in Octal format
                    System.out.printf("Please enter the number value to be converted: ");
                    numberValue = sc.nextLine();
                    if(NumberConverter.isOctal(numberValue)) {
                        System.out.printf("\n[Number Values For Octal -- %s]\n%-12s %s\n%-12s %s\n%-12s %s\n%-12s %s\n\n", 
                        numberValue,
                        "Decimal", NumberConverter.convertOctalToDecimal(numberValue), 
                        "Binary", NumberConverter.convertDecimalToBinary(NumberConverter.convertOctalToDecimal(numberValue)), 
                        "Octal", numberValue,
                        "Hexadecimal", NumberConverter.convertDecimalToHexadecimal(NumberConverter.convertOctalToDecimal(numberValue)));   
                    }
                    else { System.out.printf("Error: Invalid format. Try again.\n\n"); }
                    break;
                case '4':
                    // Prompt user to enter a number value in Hexadecimal format
                    System.out.printf("Please enter the number value to be converted: ");
                    numberValue = sc.nextLine();
                    if(NumberConverter.isHexadecimal(numberValue)) {
                        System.out.printf("\n[Number Values For Hexadecimal -- %s]\n%-12s %s\n%-12s %s\n%-12s %s\n%-12s %s\n\n", 
                        numberValue,
                        "Decimal", NumberConverter.convertHexadecimalToDecimal(numberValue), 
                        "Binary", NumberConverter.convertDecimalToBinary(NumberConverter.convertHexadecimalToDecimal(numberValue)), 
                        "Octal", NumberConverter.convertDecimalToOctal(NumberConverter.convertHexadecimalToDecimal(numberValue)),
                        "Hexadecimal", numberValue);
                    }
                    else { System.out.printf("Error: Invalid format. Try again.\n\n"); }
                    break;
                // Display error if entering an invalid option
                default: 
                    System.out.printf("Error: Invalid input. Try again.\n\n");
                    break;
            }
        }
        // Display error if entering an invalid option
        else {
            System.out.printf("Error: Invalid input. Try again.\n\n");
        }
    }
}