/*  NumberConverter.java

    Purpose: The NumberConverter program is a helper class that contains static methods for identifying and 
        converting 4 types of numbers, which include the following formats: Decimal, Binary, Octal, and Hexadecimal.

    Input(s): N/A
    Output(s): N/A
*/
public class NumberConverter {
    /*  Method Name: isDecimal
        Description: The method checks if a String decimal input is valid.

        @returns boolean
    */
    public static boolean isDecimal(String input) {
        boolean check = true;
        for(int i = 0; i < input.length(); i++) {
            if(!Character.isDigit(input.charAt(i))) {
                check = false;
                return check;
            }
        }
        return check;
    }

    /*  Method Name: isBinary
        Description: The method checks if a String binary input is valid.

        @returns boolean
    */
    public static boolean isBinary(String input) {
        boolean check = true;
        for(int i = 0; i < input.length(); i++) {
            if(!Character.isDigit(input.charAt(i))) {
                check = false;
                return check;
            }
            else {
                if(Character.getNumericValue(input.charAt(i)) < 0 || Character.getNumericValue(input.charAt(i)) > 1) {
                    check = false;
                    return check;
                }
            }
        }
        return check;
    }

    /*  Method Name: isOctal
        Description: The method checks if a String octal input is valid.

        @returns boolean
    */
    public static boolean isOctal(String input) {
        boolean check = true;
        for(int i = 0; i < input.length(); i++) {
            if(!Character.isDigit(input.charAt(i))) {
                check = false;
                return check;
            }
            else {
                if(Character.getNumericValue(input.charAt(i)) < 0 || Character.getNumericValue(input.charAt(i)) > 7) {
                    check = false;
                    return check;
                }
            }
        }
        return check;
    }

    /*  Method Name: isHexadecimal
        Description: The method checks if a String hexadecimal input is valid.

        @returns boolean
    */
    public static boolean isHexadecimal(String input) {
        boolean check = true;
        for(int i = 0; i < input.length(); i++) {
            if(!Character.isLetterOrDigit(input.charAt(i))) {
                check = false;
                return check;
            }
            else {
                if(Character.isLetter(input.charAt(i)) && Character.isUpperCase(input.charAt(i))) {
                    if(input.charAt(i) < 'A' || input.charAt(i) > 'F') {
                        check = false;
                        return check;
                    }
                }
                else if(Character.isLetter(input.charAt(i)) && Character.isLowerCase(input.charAt(i))) {
                    if(input.charAt(i) < 'a' || input.charAt(i) > 'f') {
                        check = false;
                        return check;
                    }
                }
            }
        }
        return check;
    }

    /*  Method Name: convertDecimalToBinary
        Description: The method processes a String decimal input and converts it to binary.

        @returns String
    */
    public static String convertDecimalToBinary(String input) {
        // Temporary variables for calculation
        int quotient = Integer.parseInt(input);
        int remainder;
        String result = "";
        // Iterate until decimal number reaches 0
        while(quotient != 0) {
            remainder = quotient % 2;
            quotient = quotient / 2;
            result = remainder + result;
        }
        return result;
    }

    /*  Method Name: convertDecimalToOctal
        Description: The method processes a String decimal input and converts it to octal.

        @returns String
    */
    public static String convertDecimalToOctal(String input) {
        // Temporary variables for calculation
        int quotient = Integer.parseInt(input);
        int remainder;
        String result = "";
        // Iterate until decimal number reaches 0
        while(quotient != 0) {
            remainder = quotient % 8;
            quotient = quotient / 8;
            result = remainder + result;
        }
        return result;
    }

    /*  Method Name: convertDecimalToHexadecimal
        Description: The method processes a String decimal input and converts it to hexadecimal.

        @returns String
    */
    public static String convertDecimalToHexadecimal(String input) {
        // Temporary variables for calculation
        int quotient = Integer.parseInt(input);
        int remainder;
        String result = "";
        // Iterate until decimal number reaches 0
        while(quotient != 0) {
            remainder = quotient % 16;
            quotient = quotient / 16;
            // result = remainder + result;
            if(remainder > 9) {
                switch(remainder) {
                    case 10: result = 'A' + result; break;
                    case 11: result = 'B' + result; break;
                    case 12: result = 'C' + result; break;
                    case 13: result = 'D' + result; break;
                    case 14: result = 'E' + result; break;
                    case 15: result = 'F' + result; break;
                    default: System.out.printf("Something went wrong!\n"); break;
                }
            }
            else {
                result = remainder + result;
            }
        }
        return result;
    }

    /*  Method Name: convertBinaryToDecimal
        Description: The method processes a String binary input and converts it to decimal.

        @returns String
    */
    public static String convertBinaryToDecimal(String input) {
        // Temporary variables for calculation
        int exponent = input.length() - 1;
        int total = 0;
        // Do not run if invalid input
        // Otherwise process the input
        if(!isBinary(input))
            System.out.printf("Error: invalid input for conversion.\n");
        else {
            // Iterate until all characters are processed
            for(int i = 0; i < input.length(); i++) {
                total = total + (Character.getNumericValue(input.charAt(i)) * (int)Math.pow(2, exponent));
                exponent--;
            }
        }
        return Integer.toString(total); 
    }

    /*  Method Name: convertOctalToDecimal
        Description: The method processes a String octal input and converts it to decimal.

        @returns String
    */
    public static String convertOctalToDecimal(String input) {
        // Temporary variables for calculation
        int exponent = input.length() - 1;
        int total = 0;
        // Do not run if invalid input
        // Otherwise process the input
        if(!isOctal(input))
            System.out.printf("Error: invalid input for conversion.\n");
        else {
            // Iterate until all characters are processed
            for(int i = 0; i < input.length(); i++) {
                total = total + (Character.getNumericValue(input.charAt(i)) * (int)Math.pow(8, exponent));
                exponent--;
            }
        }
        return Integer.toString(total);
    }

    /*  Method Name: convertHexadecimalToDecimal
        Description: The method processes a String hexadecimal input and converts it to decimal.

        @returns String
    */
    public static String convertHexadecimalToDecimal(String input) {
        // Temporary variables for calculation
        int exponent = input.length() - 1;
        int total = 0;
        // Do not run if invalid input
        // Otherwise process the input
        if(!isHexadecimal(input))
            System.out.printf("Error: invalid input for conversion.\n");
        else {
            // Iterate until all characters are processed
            for(int i = 0; i < input.length(); i++) {
                if((input.charAt(i) >= 'A' && input.charAt(i) <= 'F') || 
                    (input.charAt(i) >= 'a' && input.charAt(i) <= 'f')) {
                    switch(input.charAt(i)) {
                        case 'A': case 'a':
                            total = total + (10 * (int)Math.pow(16, exponent)); break;
                        case 'B': case 'b':
                            total = total + (11 * (int)Math.pow(16, exponent)); break;
                        case 'C': case 'c':
                            total = total + (12 * (int)Math.pow(16, exponent)); break;
                        case 'D': case 'd':
                            total = total + (13 * (int)Math.pow(16, exponent)); break;
                        case 'E': case 'e':
                            total = total + (14 * (int)Math.pow(16, exponent)); break;
                        case 'F': case 'f':
                            total = total + (15 * (int)Math.pow(16, exponent)); break;
                        default:
                            System.out.printf("Something went wrong!\n"); break;
                    }
                }
                else {
                    total = total + (Character.getNumericValue(input.charAt(i)) * (int)Math.pow(16, exponent));
                }
                exponent--;
            }
        }
        return Integer.toString(total);
    }

    /*  Method Name: main
        Description: The method tests the functionality of the NumberConverter methods.

        @returns N/A
    */
    // public static void main(String[] args) throws Exception {
    //     // Test for boolean checks
    //     String testValue = "1001";
    //     System.out.printf("Is %s a decimal value? %b\n", testValue, NumberConverter.isDecimal(testValue));
    //     System.out.printf("Is %s a binary value? %b\n", testValue, NumberConverter.isBinary(testValue));
    //     System.out.printf("Is %s an octal value? %b\n", testValue, NumberConverter.isOctal(testValue));
    //     System.out.printf("Is %s a hexadecimal value? %b\n", testValue, NumberConverter.isHexadecimal(testValue));
    //     // Test for conversions, Dec >> Bin/Oct/Hex
    //     testValue = "31";
    //     System.out.printf("Input value: %s || From decimal to binary: %s\n", testValue, NumberConverter.convertDecimalToBinary(testValue));
    //     System.out.printf("Input value: %s || From decimal to octal: %s\n", testValue, NumberConverter.convertDecimalToOctal(testValue));
    //     System.out.printf("Input value: %s || From decimal to hexadecimal: %s\n", testValue, NumberConverter.convertDecimalToHexadecimal(testValue));
    //     // Test for conversions, Bin/Oct/Hex >> Dec
    //     testValue = "1001";
    //     System.out.printf("Input value: %s || From binary to decimal: %s\n", testValue, NumberConverter.convertBinaryToDecimal(testValue));
    //     testValue = "31";
    //     System.out.printf("Input value: %s || From octal to decimal: %s\n", testValue, NumberConverter.convertOctalToDecimal(testValue));
    //     testValue = "FF";
    //     System.out.printf("Input value: %s || From hexadecimal to decimal: %s\n", testValue, NumberConverter.convertHexadecimalToDecimal(testValue));
    // }
}