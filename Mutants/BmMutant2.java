public class BmMutant2 extends BiggestMaths {
    @Override
    public boolean valueOutOfBounds(double value) {
        return (value < 13 || value == 99);
    }
}
