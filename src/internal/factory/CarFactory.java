package internal.factory;

import internal.deliver.Car;
import internal.deliver.DeliverService;

// Factory for creation of Car deliver
public class CarFactory extends DeliverService {
    // returning a new CarDeliver
    @Override
    public DeliverFactory createDeliver() {
        return new Car();
    }
}
