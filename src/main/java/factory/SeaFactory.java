package factory;

public class SeaFactory extends Logistics{
    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
