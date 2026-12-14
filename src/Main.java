import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        System.out.println("Type in the name of the data test you wish to test: ");
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine().trim();

        ReadFile data = new ReadFile(userInput);
        StringBuilder out = new StringBuilder();
        int problemNum = 0;
        int numOfLines = data.getLines().size() - 1;
        int lineNum = 1;


        out.append("Results\n");
        for (String s : data.getLines()) {
            if (s.isEmpty()) continue;
            if (s.equals("=")) break;
            CheckLine cl = new CheckLine(s);
            ArrayList<String> result = cl.getResults();


            //Adding results into a single string for an output
            out.append("Problem ").append(++problemNum).append("\n");
            if (result.isEmpty()) {
                out.append("  IMPOSSIBLE\n");
            } else {
                for (String r : result) {
                    out.append("  ").append(r).append("\n");
                }
            }


            //Timer for telling the progress of the code
            if (lineNum % 10 == 0 && lineNum < 200) {
                System.out.println("Lines: " + lineNum + "/" + numOfLines + " completed.");
            } else if (lineNum % 50 == 0){
                System.out.println("Lines: " + lineNum + "/" + numOfLines + " completed.");
            } else if (lineNum == numOfLines) {
                System.out.println("Lines: " + lineNum + "/" + numOfLines + " completed.");
                System.out.println("Completed!");
            }
            lineNum++;

        }
        System.out.print(out);
    }
}