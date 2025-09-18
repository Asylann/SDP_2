package internal.factory;

import internal.deliver.Bike;
import internal.deliver.DeliverService;

// Factory for creation of Bike deliver
public class BikeFactory extends DeliverService {
    // returning a new BikeDeliver
    @Override
    public DeliverFactory createDeliver() {
        return new Bike();
    }
}
