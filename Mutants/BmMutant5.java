import java.util.List;

public class BmMutant5 extends BiggestMaths {
    @Override
    public List<Double> subtract(List<Double> values) {
        double difference = values.get(0);
        for (int i = 1; i < values.size(); i++) {
            difference %= values.get(i);
        }
        return List.of(difference);
    }
}
