public class BmMutant1 extends BiggestMaths {
    @Override
    public boolean valueOutOfBounds(double value) {
        // MUTANT: crp 13 -> 0
        return (value < 0 || value > 99);
    }
}
