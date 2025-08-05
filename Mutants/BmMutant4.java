import java.util.List;

public class BmMutant4 extends BiggestMaths {
    @Override
    public List<Double> multiply(List<Double> values) {
        double product = 1;
        for (double value : values) {
            product *= -Math.abs(value);
        }
        return List.of(product);
    }
}
