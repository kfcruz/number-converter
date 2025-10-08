/*  NumberConverterDriver.java

    Purpose: The NumberConverterDriver program tests the functionality of the NumberConverterUI and
        NumberConverter classes, interfacing between user and software and allowing for the conversion
        of numbers from 4 different formats: Decimal, Binary, Octal, and Hexadecimal.

    Input(s): N/A
    Output(s): N/A
*/
public class NumberConverterDriver {
    /*  Method Name: main
        Description: The method runs the NumberConverter program with the respective UI.

        @returns N/A
    */
    public static void main(String[] args) throws Exception {
        // Instantiating the NumberConverterUI class
        NumberConverterUI ncui = new NumberConverterUI();
        // Running the program
        ncui.displayTitle();
        ncui.displayNamePrompt();
        ncui.displayMenu();
    }
}