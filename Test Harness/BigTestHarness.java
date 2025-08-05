import java.io.*;
import java.util.*;

public class BigTestHarness {
    static final List<String> VALID_FLAGS = new ArrayList<>(List.of("-R", "-r", "-p", "-o", "-s", "-n", "-f", "-a", "-b"));
    static final List<String> VALID_TESTING_MODES = new ArrayList<>(List.of("RT", "RART", "MT"));
    static final String OUTPUT_FILENAME = "test_outputs\\part-3\\TestOutputs.dat";

    TestingStrategyContext context = new TestingStrategyContext();

    String runBigTestHarness(String[] args) {
        // Check the mode is valid
        if (!modeIsValid(args)) {
            throw new IllegalFormatFlagsException("Please enter a valid mode! -m <mode (RT|RART|MT)>");
        }
        // Get the mode and assign strategy
        TestingStrategy selectedTestingStrategy = getTestStrategy(args[1]);
        context.setTestingStrategy(selectedTestingStrategy);

        // Format parameters
        List<String> testingParameters = List.of(Arrays.copyOfRange(args, 2, args.length));

        //Execute testing
        try {
            context.executeTestingStrategy(testingParameters);
        } catch (IOException e) {
            return "Testing failed!";
        }
        // Pass the arguments to the testing strategy
        return "Testing Complete!";
    }

    boolean modeIsValid(String[] args) {
        // Metamorphic testing
        if (args.length < 6) {
            return false;
        }
        String selectedMode = args[1];
        if (!VALID_TESTING_MODES.contains(selectedMode)) {
            return false;
        }
        if (selectedMode.equals("RT") && args.length < 17) {
            return false;
        }
        if (selectedMode.equals("RART") && args.length < 19) {
            return false;
        }
        return true;
    }

    TestingStrategy getTestStrategy(String testingMode) {
        if (testingMode.equals("RT")) {
            return new RtTestingStrategy();
        }
        if (testingMode.equals("RART")) {
            return new RartTestingStrategy();
        }
        if (testingMode.equals("MT")) {
            return new MtTestingStrategy();
        }
        throw new RuntimeException("Unable to return TestingStrategy!");
    }

    public static void main(String[] args) {
        BigTestHarness harness = new BigTestHarness();
        System.out.println(harness.runBigTestHarness(args));
    }
}

abstract class TestingStrategy {
    String programUnderTestFilename;
    String oracleFilename;
    BiggestMaths programUnderTest = new BmMutant7();
    BiggestMaths oracle = new BiggestMaths();
    long seed;
    Random random;
    int numberOfTestCases;
    String selectedMathFunction;
    List<List<Double>> argumentBounds;
    int fMeasure = 0;
    Date startTime;

    abstract int execute(List<String> parameters) throws IOException;
    abstract void parseParameters(List<String> parameters);

    public List<String> generateTestCaseArguments(List<List<Double>> argumentBounds) {
        List<String> newValues = new ArrayList<>();
        for (List<Double> argumentBound : argumentBounds) {
            newValues.add(Double.toString(random.nextDouble(argumentBound.get(0), argumentBound.get(1))));
        }
        return newValues;
    }

    public String runJavaFile(String filename, String mathFunction, List<String> arguments) throws IOException {
        List<String> biggestMathsCommand = new ArrayList<>(List.of("java", filename, "-f", mathFunction));
        biggestMathsCommand.addAll(arguments);

        ProcessBuilder processBuilder = new ProcessBuilder(biggestMathsCommand);
        processBuilder.redirectErrorStream(true);
        processBuilder.directory(new File("src"));  // Set directory to the location of the .java files
        Process biggestMathsProcess = processBuilder.start();

        BufferedReader stdInput = new BufferedReader(new InputStreamReader(biggestMathsProcess.getInputStream()));
        String buffer = stdInput.readLine();
        biggestMathsProcess.destroy();
        return buffer;
    }

    public boolean exceptionsAreSame(Exception exception1, Exception exception2) {
        if ((exception1 == null) && (exception2 == null)) {
            return true;
        }
        if ((exception1 != null) && (exception2 != null)) {
            return exception1.getMessage().equals(exception2.getMessage());
        }
        return false;
    }

    public void printTestResultsToFile(String outputFilename, String[] commandLineArguments, int fMeasure, TestCase failingTestCase) throws IOException {
        long runID = 1;
        List<String> previousContents = new ArrayList<>();
        // Create the file if it doesn't already exist
        File outputFile = new File(outputFilename);
        if (!outputFile.exists()) {
            try {
                outputFile.createNewFile();
            } catch (IOException e) {
                throw new IOException("Unable to create file: " + outputFilename);
            }
        }
        // If the file does exist, read all the contents
        else {
            try {
                Scanner outputFileReader = new Scanner(outputFile);
                while (outputFileReader.hasNextLine()) {
                    previousContents.add(outputFileReader.nextLine());
                }
                outputFileReader.close();
            } catch (FileNotFoundException e) {
                throw new FileNotFoundException("Could not find and read from file: " + outputFilename);
            }
            // Get the most recent run ID
            if (!previousContents.isEmpty()) {
                char[] firstLine = previousContents.get(0).toCharArray();
                StringBuilder lastRunID = new StringBuilder();
                for (char firstLineChar : firstLine) {
                    if (Character.isDigit(firstLineChar)) {
                        lastRunID.append(firstLineChar);
                    }
                }
                // Increment the last run ID by 1
                runID = Integer.parseInt(lastRunID.toString()) + 1;
            }
        }

        // Open the file
        FileWriter outputFileWriter;
        try {
            outputFileWriter = new FileWriter(outputFile);
        } catch (IOException e) {
            throw new IOException("Unable to open file: " + outputFilename + " for appending");
        }

        // Create List of outputStrings, Starting with the current date
        List<String> outputStrings = new ArrayList<>(List.of("Test ID: " + runID, "Tests Runtime: " + startTime + " - " + new Date()));
        // Format the commandLineArguments
        StringBuilder argumentsOutputString = new StringBuilder();
        for (String argument : commandLineArguments) {
            argumentsOutputString.append(argument).append(" ");
        }
        outputStrings.add("Test parameters: " + argumentsOutputString.toString().strip());
        // Check if a failure occurred and process the failing test case if needed
        if (fMeasure == 0) {
            outputStrings.add("Status: All test cases passed!");
        } else {
            outputStrings.add("Status: Test case failure occurred!");
            outputStrings.add("F-Measure: " + fMeasure);
            outputStrings.add("Failed Test Case: " + failingTestCase.getArguments());
        }

        // Write the data to the file
        try {
            // Write the new data
            for (String outputString : outputStrings) {
                outputFileWriter.write(outputString + "\n");
            }
            if (!previousContents.isEmpty()) {
                outputFileWriter.write("\n\n");
            }
            for (String previousContentLine : previousContents) {
                outputFileWriter.write(previousContentLine + "\n");
            }
        } catch (IOException e) {
            throw new IOException("Unable to write data to: " + outputFilename);
        }

        // Close the file writer
        outputFileWriter.close();
    }
}

class RtTestingStrategy extends TestingStrategy {
    @Override
    public int execute(List<String> parameters) throws IOException {
    // Process parameters
        parseParameters(parameters);
        startTime = new Date();

    // Set up random number generator
        random = new Random(seed);

    // Generate and run test cases
        TestCase newTestCase = new TestCase(selectedMathFunction);
        for (int testCaseCount = 1; testCaseCount <= numberOfTestCases; testCaseCount++) {
        // Buffer fields
            String programUnderTestOutput = null, oracleOutput = null;
            Exception pUTException = null, oracleException = null;
        // Generate new test case arguments
            newTestCase.setArguments(generateTestCaseArguments(argumentBounds));
            System.out.println(newTestCase.getArguments());
        // Run the test
            try {
                programUnderTestOutput = programUnderTest.resultsToString(programUnderTest.runBiggestMaths(newTestCase.toParameterStringArray()));
                //programUnderTestOutput = runJavaFile(programUnderTestFilename, selectedMathFunction, newTestCase.getArguments());
            } catch (IllegalArgumentException e) {
                pUTException = e;
            }
            try {
                oracleOutput = oracle.resultsToString(oracle.runBiggestMaths(newTestCase.toParameterStringArray()));
                //oracleOutput = runJavaFile(oracleFilename, selectedMathFunction, newTestCase.getArguments());
            } catch (IllegalArgumentException e) {
                oracleException = e;
            }
        // Compare Results
            // If an exception was thrown, compare the messages
            if (pUTException != null || oracleException != null) {
                System.out.println("Comparing exceptions: " + pUTException + " to " + oracleException);
                if (!exceptionsAreSame(pUTException, oracleException)) {
                    fMeasure = testCaseCount;
                    break;
                }
            }
            // No exception, then compare the outputs of the pUT to the oracle, and fail if different
            else {
                System.out.println("Comparing outputs: " + programUnderTestOutput + " to " + oracleOutput);
                if (!Objects.equals(programUnderTestOutput, oracleOutput)) {
                    fMeasure = testCaseCount;
                    break;
                }
            }
        }

    // Output the testing results to a file
        try {
            printTestResultsToFile(BigTestHarness.OUTPUT_FILENAME, parameters.toArray(new String[0]), fMeasure, newTestCase);
        } catch (IOException e) {
            throw new IOException("Unable to export test results to output file!");
        }

    // Return the fMeasure (0 if all passed)
        return fMeasure;
    }

    @Override
    public void parseParameters(List<String> parameters) {
        // Read flags and inputs
        String flag, value = null;
        int argumentCount = 0;
        for (int i = 0; i < parameters.size(); i += 2) {
            if (BigTestHarness.VALID_FLAGS.contains(parameters.get(i))) {
                flag = parameters.get(i);
            } else {
                throw new IllegalArgumentException("Parameter " + parameters.get(i) + " is an invalid flag!");
            }

            // -b is the only flag with multiple inputs
            if (!Objects.equals(flag, "-b")) {
                try {
                    value = parameters.get(i+1);
                } catch (IndexOutOfBoundsException e) {
                    throw new IllegalFormatFlagsException("Flags must have values after them!");
                }
            }

            if (Objects.equals(flag, "-p")) {
                programUnderTestFilename = value;
            }
            else if (Objects.equals(flag, "-o")) {
                oracleFilename = value;
            }
            else if (Objects.equals(flag, "-s")) {
                seed = Long.parseLong(value);
            }
            else if (Objects.equals(flag, "-n")) {
                numberOfTestCases = Integer.parseInt(value);
            }
            else if (Objects.equals(flag, "-f")) {
                selectedMathFunction = value;
            }
            else if (Objects.equals(flag, "-a")) {
                argumentCount = Integer.parseInt(value);
            }
            // Read argumentCount number of bounds,
            else if (Objects.equals(flag, "-b")) {
                argumentBounds = new ArrayList<>();
                double lowerBound, upperBound;
                for (int j = 0; j < argumentCount; j++) {
                    try {
                        lowerBound = Double.parseDouble(parameters.get(++i));
                        upperBound = Double.parseDouble(parameters.get(++i));
                    } catch (IndexOutOfBoundsException e) {
                        throw new IllegalFormatFlagsException("Number of bounds must be double the number of arguments");
                    }
                    argumentBounds.add(new ArrayList<>(List.of(lowerBound, upperBound)));
                }
            }
        }
    }
}

class RartTestingStrategy extends TestingStrategy {
    double targetExclusionRatio;
    double targetExclusionArea;

    @Override
    public int execute(List<String> parameters) throws IOException {
        // Read flags
        parseParameters(parameters);
        // Calculate exclusion area
        double xDistance = argumentBounds.get(0).get(0) - argumentBounds.get(0).get(1);
        double yDistance = argumentBounds.get(1).get(0) - argumentBounds.get(1).get(1);
        targetExclusionArea = xDistance * yDistance * targetExclusionRatio;

        // Prepare Pseudo-Random Number Generator
        random = new Random(seed);

    // Testing variables
        int fMeasure = 0;   // F-measure, remains 0 if no test cases fail
        List<TestCase> passedTestCases = new ArrayList<>();
        TestCase newTestCase = new TestCase(selectedMathFunction);
    // Run numberOfTestCases test cases
        for (int testCaseCount = 1; testCaseCount <= numberOfTestCases; testCaseCount++) {
        // Buffer fields
            String programUnderTestOutput = null, oracleOutput = null;
            Exception pUTException = null, oracleException = null;
        // Generate new test case arguments
            // Check if test case is in a restriction zone, and if so, generate a new one, repeat until test case is not in restricted zone
            do {
                newTestCase.setArguments(generateTestCaseArguments(argumentBounds));
            } while (testCaseIsInRestrictionZone(newTestCase, passedTestCases));
            System.out.println(newTestCase.getArguments());
        // Run the test
            try {
                programUnderTestOutput = programUnderTest.resultsToString(programUnderTest.runBiggestMaths(newTestCase.toParameterStringArray()));
                //programUnderTestOutput = runJavaFile(programUnderTestFilename, selectedMathFunction, testCaseArguments);
            } catch (IllegalArgumentException e) {
                pUTException = e;
            }
            try {
                oracleOutput = oracle.resultsToString(oracle.runBiggestMaths(newTestCase.toParameterStringArray()));
                //oracleOutput = runJavaFile(oracleFilename, selectedMathFunction, testCaseArguments);
            } catch (IllegalArgumentException e) {
                oracleException = e;
            }
        // Compare Results
            // If an exception was thrown, compare the messages
            if (pUTException != null || oracleException != null) {
                System.out.println("Comparing exceptions: " + pUTException + " to " + oracleException);
                if (!exceptionsAreSame(pUTException, oracleException)) {
                    fMeasure = testCaseCount;
                    break;
                }
            }
            // No exception, then compare the outputs of the pUT to the oracle, and fail if different
            else {
                System.out.println("Comparing outputs: " + programUnderTestOutput + " to " + oracleOutput);
                if (!Objects.equals(programUnderTestOutput, oracleOutput)) {
                    fMeasure = testCaseCount;
                    break;
                }
            }
            // If the test case passed, add it to the collection
            passedTestCases.add(newTestCase);
        }

    // Output the testing results to a file
        try {
            printTestResultsToFile(BigTestHarness.OUTPUT_FILENAME, parameters.toArray(new String[0]), fMeasure, newTestCase);
        } catch (IOException e) {
            throw new IOException("Unable to export test results to output file!");
        }

    // Return the F-measure (0 if all tests passed)
        return fMeasure;
    }

    @Override
    public void parseParameters(List<String> parameters) {
        // Get exclusion ratio
        if (!parameters.get(0).equals("-R")) {
            throw new IllegalFormatFlagsException("Please enter exclusion ratio!");
        }
        targetExclusionRatio = Double.parseDouble(parameters.get(1));

        // Read flags and inputs like RT
        String flag, value = null;
        int argumentCount = 0;
        for (int i = 2; i < parameters.size(); i += 2) {
            if (BigTestHarness.VALID_FLAGS.contains(parameters.get(i))) {
                flag = parameters.get(i);
            } else {
                throw new IllegalArgumentException("Parameter " + parameters.get(i) + " is an invalid flag!");
            }

            // -b is the only flag with multiple inputs
            if (!Objects.equals(flag, "-b")) {
                try {
                    value = parameters.get(i+1);
                } catch (IndexOutOfBoundsException e) {
                    throw new IllegalFormatFlagsException("Flags must have values after them!");
                }
            }

            if (Objects.equals(flag, "-p")) {
                programUnderTestFilename = value;
            }
            else if (Objects.equals(flag, "-o")) {
                oracleFilename = value;
            }
            else if (Objects.equals(flag, "-s")) {
                seed = Long.parseLong(value);
            }
            else if (Objects.equals(flag, "-n")) {
                numberOfTestCases = Integer.parseInt(value);
            }
            else if (Objects.equals(flag, "-f")) {
                selectedMathFunction = value;
            }
            else if (Objects.equals(flag, "-a")) {
                argumentCount = Integer.parseInt(value);
            }
            // Read argumentCount number of bounds,
            else if (Objects.equals(flag, "-b")) {
                argumentBounds = new ArrayList<>();
                double lowerBound, upperBound;
                for (int j = 0; j < argumentCount; j++) {
                    try {
                        lowerBound = Double.parseDouble(parameters.get(++i));
                        upperBound = Double.parseDouble(parameters.get(++i));
                    } catch (IndexOutOfBoundsException e) {
                        throw new IllegalFormatFlagsException("Number of bounds must be double the number of arguments");
                    }
                    argumentBounds.add(new ArrayList<>(List.of(lowerBound, upperBound)));
                }
            }
        }
    }

    public boolean testCaseIsInRestrictionZone(TestCase newTestCase, List<TestCase> oldTestCases) {
        if (oldTestCases == null) {
            return false;
        }
        if (oldTestCases.isEmpty()) {
            return false;
        }
        int n = oldTestCases.size();
        double exclusionZoneRadius = Math.sqrt((targetExclusionArea)/(n * Math.PI));    // Formula from Dave Towey IJSEKE paper p. 6
        for (TestCase oldTestCase : oldTestCases) {
            double testCaseDistance = getDistanceBetweenTestCases(newTestCase, oldTestCase);
            if (testCaseDistance <= exclusionZoneRadius) {
                return true;
            }
        }
        return false;
    }

    public double getDistanceBetweenTestCases(TestCase testCase1, TestCase testCase2) {
        return Math.sqrt(Math.pow(Double.parseDouble(testCase1.getArguments().get(0)) - Double.parseDouble(testCase2.getArguments().get(0)), 2) + Math.pow(Double.parseDouble(testCase1.getArguments().get(1)) - Double.parseDouble(testCase2.getArguments().get(1)), 2));
    }
}

class MtTestingStrategy extends TestingStrategy {
    @Override
    public int execute(List<String> parameters) {
        return 1;
    }

    @Override
    public void parseParameters(List<String> parameters) {

    }

    public boolean mr1() {
        return false;
    }
}

class TestingStrategyContext {
    private TestingStrategy testingStrategy;

    public void setTestingStrategy(TestingStrategy testingStrategy) {
        this.testingStrategy = testingStrategy;
    }

    public int executeTestingStrategy(List<String> parameters) throws IOException {
        return testingStrategy.execute(parameters);
    }
}

class TestCase {
    String selectedMathFunction;
    List<String> arguments;

    public TestCase(String selectedMathFunction) {
        this.selectedMathFunction = selectedMathFunction;
    }
    public TestCase() {
        this("add");
    }

    public void setArguments(List<String> arguments) {
        this.arguments = arguments;
    }
    public List<String> getArguments() {
        return arguments;
    }

    public String[] toParameterStringArray() {
        List<String> testCaseList = new ArrayList<>(List.of("-f", selectedMathFunction));
        testCaseList.addAll(this.arguments);
        return testCaseList.toArray(new String[0]);
    }
}