import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CheckLineTest {

    //Testing if results from the base cases that were give are true
    //This test also confirms leading zero's don't exist and unary operations don't exist.
    @org.junit.jupiter.api.Test
    void getResultsTest1() {
        CheckLine cl = new CheckLine("2100100=");

        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of("2100-100=", "2*100*10+0=", "2*100*10-0="));


        assertEquals(expected, actual);
    }

    //Testing if results from the base cases that were give are true
    @org.junit.jupiter.api.Test
    void getResultsTest2() {
        CheckLine cl = new CheckLine("77=");

        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing to make sure that it does it in order of operations,IE, parenthesis don't exist
    //(98+2)*20 shouldn't exist for this case
    @org.junit.jupiter.api.Test
    void getResultsTest3() {
        CheckLine cl = new CheckLine("98220=");

        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing to make sure that the case in which no operators exist but the answer is 2000 will give the result of nothing
    @org.junit.jupiter.api.Test
    void getResultsTest4() {
        CheckLine cl = new CheckLine("2000=");

        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing if the size of our string is less than 3 digits if it will give impossible
    @org.junit.jupiter.api.Test
    void getResultsTest5() {
        CheckLine cl = new CheckLine("333=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing if the size of our string is less than 3 digits if it will give impossible
    @org.junit.jupiter.api.Test
    void getResultsTest6() {
        CheckLine cl = new CheckLine("3=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing if impossible results exist for strings greater than 3 digits
    @org.junit.jupiter.api.Test
    void getResultsTest7() {
        CheckLine cl = new CheckLine("00000000=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing if impossible results exist for strings greater than 3 digits
    @org.junit.jupiter.api.Test
    void getResultsTest8() {
        CheckLine cl = new CheckLine("11111111=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of());


        assertEquals(expected, actual);
    }

    //Testing if it will return out of range for something greater than 9 digits
    @org.junit.jupiter.api.Test
    void getResultsTest9() {
        CheckLine cl = new CheckLine("11111111111=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of("Outside Range."));


        assertEquals(expected, actual);
    }

    //Testing it will give a result that has only a negative operator in it.
    @org.junit.jupiter.api.Test
    void getResultsTest10() {
        CheckLine cl = new CheckLine("20022=");
        ArrayList<String> actual = cl.getResults();
        ArrayList<String> expected = new ArrayList<>(List.of("2002-2="));


        assertEquals(expected, actual);
    }
}