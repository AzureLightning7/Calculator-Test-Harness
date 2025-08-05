import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BiggestMathsTest {
    BiggestMaths biggestMaths;
    @BeforeEach
    void setUp() {
        biggestMaths = new BmMutant7();
    }
    
    
    // Tests for only accepting values (integers and real numbers) between 13 and 99
    @Test
    void integerLessThanThirteen_throwsIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "12"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void integerGreaterThanNinetyNine_throwsIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "100"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void integerBetweenThirteenAndNinetyNine_doesNotThrowIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void realNumberLessThanThirteen_throwsIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "12.9"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));

    }
    @Test
    void realNumberGreaterThanNinetyNine_throwsIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "99.1"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void realNumberBetweenThirteenAndNinetyNine_doesNotThrowIllegalArgumentException() {
        // Run BiggestMaths in a new Process
        String[] arguments = {"-f", "square", "56.5"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }


    // Tests for only accepting the valid mathematical functions
    @Test
    void invalidFlagCharacter_throwsIllegalArgumentException() {
        String[] arguments = {"-g", "add", "13", "99"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagAddFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "add", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagSubtractFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "subtract", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagMultiplyFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "multiply", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagDivideFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "divide", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagSquareFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "square", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagSquareRootFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "root", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagTangentFunction_doesNotThrowIllegalArgumentException() {
        String[] arguments = {"-f", "tangent", "56"};
        assertDoesNotThrow(() -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidAddFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "addd", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidSubtractFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "subtractt", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidMultiplyFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "multiplyy", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidDivideFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "dividee", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidSquareFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "squaree", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidSquareRootFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "squareroott", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }
    @Test
    void flagInvalidTangentFunction_throwsIllegalArgumentException() {
        String[] arguments = {"-f", "tangentt", "56"};
        assertThrows(IllegalArgumentException.class, () -> BiggestMaths.main(arguments));
    }


    // Tests for the add math function
    @Test
    void addTwoIntegers_returnsTheirSum() throws IOException {
        double num1 = 13, num2 = 99;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2), result);
    }
    @Test
    void addThreeIntegers_returnsTheirSum() throws IOException {
        double num1 = 13, num2 = 56, num3 = 99;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2 + num3), result);
    }
    @Test
    void addFourIntegers_returnsTheirSum() throws IOException {
        double num1 = 13, num2 = 56, num3 = 65, num4 = 99;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2 + num3 + num4), result);
    }
    @Test
    void addTwoRealNumbers_returnsTheirSum() throws IOException {
        double num1 = 13.13, num2 = 89.89;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2), result);
    }
    @Test
    void addThreeRealNumbers_returnsTheirSum() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 89.89;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2 + num3), result);
    }
    @Test
    void addFourRealNumbers_returnsTheirSum() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 65.65, num4 = 89.89;
        String[] arguments = {"-f", "add", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 + num2 + num3 + num4), result);
    }


    // Tests for the subtract math function
    @Test
    void subtractTwoIntegers_returnsTheirDifference() throws IOException {
        double num1 = 99, num2 = 13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2), result);
    }
    @Test
    void subtractThreeIntegers_returnsTheirDifference() throws IOException {
        double num1 = 99, num2 = 56, num3 = 13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2 - num3), result);
    }
    @Test
    void subtractFourIntegers_returnsTheirDifference() throws IOException {
        double num1 = 99, num2 = 56, num3 = 65, num4 = 13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2 - num3 - num4), result);
    }
    @Test
    void subtractTwoRealNumbers_returnsTheirDifference() throws IOException {
        double num1 = 89.89, num2 = 13.13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2), result);
    }
    @Test
    void subtractThreeRealNumbers_returnsTheirDifference() throws IOException {
        double num1 = 89.89, num2 = 56.56, num3 = 13.13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2 - num3), result);
    }
    @Test
    void subtractFourRealNumbers_returnsTheirDifference() throws IOException {
        double num1 = 89.89, num2 = 56.56, num3 = 65.65, num4 = 13.13;
        String[] arguments = {"-f", "subtract", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 - num2 - num3 - num4), result);
    }


    // Tests for the multiply math function
    @Test
    void multiplyTwoIntegers_returnsTheirProduct() throws IOException {
        double num1 = 13, num2 = 99;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2), result);
    }
    @Test
    void multiplyThreeIntegers_returnsTheirProduct() throws IOException {
        double num1 = 13, num2 = 56, num3 = 99;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2 * num3), result);
    }
    @Test
    void multiplyFourIntegers_returnsTheirProduct() throws IOException {
        double num1 = 13, num2 = 56, num3 = 65, num4 = 99;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2 * num3 * num4), result);
    }
    @Test
    void multiplyTwoRealNumbers_returnsTheirProduct() throws IOException {
        double num1 = 13.13, num2 = 89.89;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2), result);
    }
    @Test
    void multiplyThreeRealNumbers_returnsTheirProduct() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 89.89;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2 * num3), result);
    }
    @Test
    void multiplyFourRealNumbers_returnsTheirProduct() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 65.65, num4 = 89.89;
        String[] arguments = {"-f", "multiply", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 * num2 * num3 * num4), result);
    }


    // Tests for the divide math function
    @Test
    void divideTwoIntegers_returnsTheirQuotient() throws IOException {
        double num1 = 99, num2 = 13;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2), result);
    }
    @Test
    void divideThreeIntegers_returnsTheirQuotient() throws IOException {
        double num1 = 99, num2 = 56, num3 = 13;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2 / num3), result);
    }
    @Test
    void divideFourIntegers_returnsTheirQuotient() throws IOException {
        double num1 = 13, num2 = 56, num3 = 65, num4 = 99;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2 / num3 / num4), result);
    }
    @Test
    void divideTwoRealNumbers_returnsTheirQuotient() throws IOException {
        double num1 = 13.13, num2 = 89.89;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2), result);
    }
    @Test
    void divideThreeRealNumbers_returnsTheirQuotient() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 89.89;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2 / num3), result);
    }
    @Test
    void divideFourRealNumbers_returnsTheirQuotient() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 65.65, num4 = 89.89;
        String[] arguments = {"-f", "divide", Double.toString(num1), Double.toString(num2), Double.toString(num3), Double.toString(num4)};
        double result = Double.parseDouble(runBiggestMaths(List.of(arguments)).get(0));
        assertEquals((num1 / num2 / num3 / num4), result);
    }


    // Tests for the square math function
    @Test
    void squareOneInteger_returnsItsSquare() throws IOException {
        double num = 13;
        String[] arguments = {"-f", "square", Double.toString(num)};
        String expected = Double.toString(Math.pow(num, 2));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void squareTwoIntegers_returnsTheirSquares() throws IOException {
        double num1 = 13, num2 = 99;
        String[] arguments = {"-f", "square", Double.toString(num1), Double.toString(num2)};
        String expected = Math.pow(num1, 2) + " " + Math.pow(num2, 2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void squareThreeIntegers_returnsTheirSquares() throws IOException {
        double num1 = 13, num2 = 56, num3 = 99;
        String[] arguments = {"-f", "square", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.pow(num1, 2) + " " +
                Math.pow(num2, 2) + " " +
                Math.pow(num3, 2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void squareOneRealNumber_returnsItsSquare() throws IOException {
        double num = 13.13;
        String[] arguments = {"-f", "square", Double.toString(num)};
        String expected = Double.toString(Math.pow(num, 2));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void squareTwoRealNumbers_returnsTheirSquares() throws IOException {
        double num1 = 13.13, num2 = 98.98;
        String[] arguments = {"-f", "square", Double.toString(num1), Double.toString(num2)};
        String expected = Math.pow(num1, 2) + " " + Math.pow(num2, 2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void squareThreeRealNumbers_returnsTheirSquares() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 98.98;
        String[] arguments = {"-f", "square", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.pow(num1, 2) + " " + Math.pow(num2, 2) + " " + Math.pow(num3, 2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }


    // Tests for the square root math function
    @Test
    void takeTheRootOfOneInteger_returnsItsSquareRoot() throws IOException {
        double num = 16;
        String[] arguments = {"-f", "root", Double.toString(num)};
        String expected = Double.toString(Math.sqrt(num));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheRootOfTwoIntegers_returnsTheirSquareRoots() throws IOException {
        double num1 = 16, num2 = 99;
        String[] arguments = {"-f", "root", Double.toString(num1), Double.toString(num2)};
        String expected = Math.sqrt(num1) + " " + Math.sqrt(num2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheRootOfThreeIntegers_returnsTheirSquareRoots() throws IOException {
        double num1 = 16, num2 = 56, num3 = 99;
        String[] arguments = {"-f", "root", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.sqrt(num1) + " " + Math.sqrt(num2) + " " + Math.sqrt(num3);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheRootOfOneRealNumber_returnsItsSquareRoot() throws IOException {
        double num = 16.16;
        String[] arguments = {"-f", "root", Double.toString(num)};
        String expected = Double.toString(Math.sqrt(num));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheRootOfTwoRealNumbers_returnsTheirSquareRoots() throws IOException {
        double num1 = 16.16, num2 = 98.98;
        String[] arguments = {"-f", "root", Double.toString(num1), Double.toString(num2)};
        String expected = Math.sqrt(num1) + " " + Math.sqrt(num2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheRootOfThreeRealNumbers_returnsTheirSquareRoots() throws IOException {
        double num1 = 16.16, num2 = 56.56, num3 = 98.98;
        String[] arguments = {"-f", "root", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.sqrt(num1) + " " + Math.sqrt(num2) + " " + Math.sqrt(num3);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }


    // Tests for the tangent math function
    @Test
    void takeTheTangentOfOneInteger_returnsItsTangent() throws IOException {
        double num = 13;
        String[] arguments = {"-f", "tangent", Double.toString(num)};
        String expected = Double.toString(Math.tan(num));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheTangentOfTwoIntegers_returnsTheirTangents() throws IOException {
        double num1 = 13, num2 = 99;
        String[] arguments = {"-f", "tangent", Double.toString(num1), Double.toString(num2)};
        String expected = Math.tan(num1) + " " + Math.tan(num2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheTangentOfThreeIntegers_returnsTheirTangents() throws IOException {
        double num1 = 13, num2 = 56, num3 = 99;
        String[] arguments = {"-f", "tangent", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.tan(num1) + " " + Math.tan(num2) + " " + Math.tan(num3);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheTangentOfOneRealNumber_returnsItsTangent() throws IOException {
        double num = 13.13;
        String[] arguments = {"-f", "tangent", Double.toString(num)};
        String expected = Double.toString(Math.tan(num));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheTangentOfTwoRealNumbers_returnsTheirTangents() throws IOException {
        double num1 = 13.13, num2 = 98.98;
        String[] arguments = {"-f", "tangent", Double.toString(num1), Double.toString(num2)};
        String expected = Math.tan(num1) + " " + Math.tan(num2);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }
    @Test
    void takeTheTangentOfThreeRealNumbers_returnsTheirTangents() throws IOException {
        double num1 = 13.13, num2 = 56.56, num3 = 98.98;
        String[] arguments = {"-f", "tangent", Double.toString(num1), Double.toString(num2), Double.toString(num3)};
        String expected = Math.tan(num1) + " " + Math.tan(num2) + " " + Math.tan(num3);
        String result = runBiggestMaths(List.of(arguments)).get(0);
        assertEquals(expected, result);
    }

    @Test
    void takeTheTangentOfPiRealNumber_returnsItsTangent() throws IOException {
        double num = 31.4159265359;
        String[] arguments = {"-f", "tangent", Double.toString(num)};
        String expected = Double.toString(Math.tan(num));
        String result = runBiggestMaths(List.of(arguments)).get(0);
        System.out.println(result);
        assertEquals(expected, result);
    }


    // Test converting results to string
    @Test
    void emptyResultsList_returnsEmptyString() {
        assertEquals("", biggestMaths.resultsToString(new ArrayList<>()));
    }

    /**
     * Runs BiggestMaths with the given list of arguments
     * Returns the lines of outputs as a list of Strings
     */
    List<String> runBiggestMaths(List<String> arguments) throws IOException {
        List<String> biggestMathsCommand = new ArrayList<>(List.of("java", "BmMutant7.java"));   // Replace the second argument with the desired class name + .java
        biggestMathsCommand.addAll(arguments);

        ProcessBuilder processBuilder = new ProcessBuilder(biggestMathsCommand);
        processBuilder.directory(new File("src"));  // Set directory to the location of the .java files
        Process biggestMathsProcess = processBuilder.start();

        BufferedReader stdInput = new BufferedReader(new InputStreamReader(biggestMathsProcess.getInputStream()));
        List<String> returnStrings = new ArrayList<>();
        String buffer;
        while ((buffer = stdInput.readLine()) != null) {
            returnStrings.add(buffer);
        }
        return returnStrings;
    }
}