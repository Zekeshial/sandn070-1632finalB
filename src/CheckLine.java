import java.util.ArrayList;
import java.util.List;

public class CheckLine {

    private String line;
    private final char[] choices = {' ', '+', '-', '*'};
    private String lineAsOnlyDigits;
    private int sizeOfOnlyDigits;
    private char[] allOperators;     // The operators that exist in between each digit
    private final ArrayList<String> results = new ArrayList<>();


    private CheckLine(){}

    public CheckLine(String data) {
        this.line = data.trim();
        this.lineAsOnlyDigits = line.substring(0, line.indexOf('='));
        this.sizeOfOnlyDigits = lineAsOnlyDigits.length();
        this.allOperators = new char[Math.max(0, sizeOfOnlyDigits - 1)];

    }

    /**
     * Gives you the result of all possible combinations that can exist with a random string of
     * digits given in the format of 000=
     * Ranging from a 1<= n <= 9
     * if the string has more than 9 digits it simply says it's outside the range.
     * @return An arrayList of strings of all the possible results that exist, if none it says impossible
     */
    public ArrayList<String> getResults () {

        //Handles if you only have the = sign
        if (sizeOfOnlyDigits == 0) {
            return results;
        }
        //If the size is between 1 and 3 digits no combination will result in 2000 be created.
        if (1 <= sizeOfOnlyDigits && sizeOfOnlyDigits <= 3) {
            return results;
        //If the size is greater than 9 simply return an empty list due to it being outside the range of the program.
        } else if (sizeOfOnlyDigits > 9){
            results.add("Outside Range.");
            return results;
        } else {
            recursiveCheck(0);
        }

        return results;
    }


    /**
     * Recursively checks each position where an operator can exist with all possible test cases.
     * @param positionToCheck the int position of the operator you are checking, 0 means if you have 2+3*4 the plus is the 0 position.
     */
    private void recursiveCheck(int positionToCheck) {
        if (positionToCheck == sizeOfOnlyDigits - 1) {
            String expression = checkingIfValid();
            if (expression != null) {
                results.add(expression + "=");
            }
            return;
        }
        for (char c : choices) {
            allOperators[positionToCheck] = c;
            recursiveCheck(positionToCheck + 1);
        }
    }


    /**
     * Once all positions of potential operators are filled up for a given string this checks if that string can equal 2000 or not
     * Will stop to save time if an operation will end up having a leading zero for one of the digits.
     * @return If true gives you the string if not returns null.
     */
    private String checkingIfValid() {

        List<Long> nums = new ArrayList<>(); //array to store the digits as longs instead of strings
        List<Character> usableOperators = new ArrayList<>();// a list for the actual operators we are using.
        StringBuilder expressionAsString = new StringBuilder(); //A string to hold the combination of both the digits and operators.

        StringBuilder cur = new StringBuilder(); //A value to manipulate and add each digit in the line of digits

        //This goes through and adds any 2 digits together if the operator is ' ', if the operator isn't ' ' or
        // our current size is the size of the all digits not it simply adds the current digit we are looking at to the string with the operator we are looking at to operators.
        for (int i = 0; i < sizeOfOnlyDigits; i++) {
            cur.append(lineAsOnlyDigits.charAt(i));
            expressionAsString.append(lineAsOnlyDigits.charAt(i));
            if (i == sizeOfOnlyDigits - 1 || this.allOperators[i] != ' ') {
                String s = cur.toString();
                if (s.length() > 1 && s.charAt(0) == '0') {
                    return null; // leading zero checker
                } else {
                    nums.add(Long.parseLong(s));
                    cur.setLength(0);
                    if (i < sizeOfOnlyDigits - 1) {
                        usableOperators.add(this.allOperators[i]);
                        expressionAsString.append(this.allOperators[i]);
                    }
                }

            }
        }
        if (usableOperators.isEmpty()) return null; // needing at least one operator checker

        // Doing operations in order of precedence
        long total = 0;
        long term = nums.get(0);
        char sign = '+'; //This is created as positive because the first number will by default be positive because we are not doing unary operations, IE, 2-3*4 = +2-3*4.

        for (int i = 0; i < usableOperators.size(); i++) {
            char op = usableOperators.get(i);
            long next = nums.get(i + 1);
            if (op == '*') {
                term *= next;
            } else {
                if (sign == '+') {
                    total += term;
                } else {
                    total -= term;
                }
                sign = op;
                term = next;
            }
        }
        if (sign == '+') {
            total += term;
        } else {
            total -= term;
        }

        if (total == 2000) {
            return  expressionAsString.toString();
        } else {
            return null;
        }
    }
}
