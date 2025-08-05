import java.util.Arrays;
import java.util.IllegalFormatFlagsException;
import java.util.List;
import java.util.Objects;

public class BmMutant7 extends BiggestMaths {
    @Override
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
        else if (!Objects.equals(this.selectedMathFunction, "square")) {
            return square(this.inputValues);
        }
        else if (Objects.equals(this.selectedMathFunction, "root")) {
            return root(this.inputValues);
        }
        else {  // Guaranteed to be tangent
            return tangent(this.inputValues);
        }
    }
}
