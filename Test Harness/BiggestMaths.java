import java.util.*;

public class BiggestMaths {
    static final List<String> VALID_MATH_FUNCTIONS = List.of("add", "subtract", "multiply", "divide", "square", "root", "tangent");
    String selectedMathFunction;
    List<Double> inputValues;

    public BiggestMaths() {
        this.selectedMathFunction = null;
        this.inputValues = new ArrayList<>();   // MUTANT 3: vie remove " = new ArrayList<>()"
    }

    public List<Double> add(List<Double> values) {
        double sum = 0;
        for (double value : values) {
            sum += value;
        }
        return new ArrayList<>(List.of(sum));
    }
    public List<Double> subtract(List<Double> values) {
        double difference = values.get(0);
        for (int i = 1; i < values.size(); i++) {
            difference -= values.get(i);    //MUTANT 5: aor - -> %
        }
        return List.of(difference);
    }

    public List<Double> multiply(List<Double> values) {
        double product = 1;
        for (double value : values) {
            product *= value;   //MUTANT 4: abs apply -abs() to value
        }
        return List.of(product);
    }

    public List<Double> divide(List<Double> values) {
        double quotient = values.get(0);
        for (int i = 1; i < values.size(); i++) {
            quotient /= values.get(i);
        }
        return List.of(quotient);
    }

    public List<Double> square(List<Double> values) {
        List<Double> squares = new ArrayList<>();
        for (double value : values) {
            squares.add(Math.pow(value, 2));
        }
        return squares;
    }

    public List<Double> root(List<Double> values) {
        List<Double> roots = new ArrayList<>();
        for (double value : values) {
            roots.add(Math.sqrt(value));
        }
        return roots;
    }

    public List<Double> tangent(List<Double> values) {
        List<Double> tangents = new ArrayList<>();
        for (double value : values) {
            tangents.add(Math.tan(value));
        }
        return tangents;
    }


    public List<Double> runBiggestMaths(String[] args) {
        // Parse flags
        if (!flagsAreValid(args)) {
            throw new IllegalFormatFlagsException("Correct flags usage: -f <mathematical function (add|subtract|multiply|divide|square|root|tangent)>");
        }
        this.selectedMathFunction = args[1];

        // Parse arguments
        for (String valueString : Arrays.copyOfRange(args, 2, args.length)) {
            double valueDouble = Double.parseDouble(valueString);
            if (valueOutOfBounds(valueDouble)) {
                throw new IllegalArgumentException("Input values must be between 13 and 99, inclusive!");
            }
            this.inputValues.add(valueDouble);
        }

        // Get results
        if (Objects.equals(this.selectedMathFunction, "add")) {
            return add(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "subtract")) {
            return subtract(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "multiply")) {
            return multiply(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "divide")) {
            return divide(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "square")) { // MUTATION 7: uoi add !
            return square(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "root")) {
            return root(this.inputValues);
        }
        else {  // Guaranteed to be tangent
            return tangent(this.inputValues);
        }
    }

    public boolean flagsAreValid(String[] args) {
        if (args.length < 3) {
            return false;
        }
        if (!Objects.equals(args[0], "-f")) {
            return false;
        }
        if (!VALID_MATH_FUNCTIONS.contains(args[1])) {
            return false;
        }
        return true;
    }

    public boolean valueOutOfBounds(double value) {
        return (value < 13 || value > 99);  // MUTANT 1: crp 13 -> 0 | MUTANT 2: ror > -> == | MUTANT 6: lor remove "|| bufferValue > 99"
    }


    public String resultsToString(List<Double> results) {
        StringBuilder stringBuilder = new StringBuilder();
        for (double result : results) {
            stringBuilder.append(result).append(" ");
        }
        return stringBuilder.toString().strip();
    }

    public static void main(String[] args) {
        BiggestMaths biggestMaths = new BiggestMaths();
        List<Double> results = biggestMaths.runBiggestMaths(args);
        if (results.isEmpty()) {
            throw new RuntimeException("Something went wrong. No results calculated!");
        }
        System.out.println(biggestMaths.resultsToString(results));
    }
}
