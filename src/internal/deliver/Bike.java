package internal.deliver;

import internal.factory.DeliverFactory;
// This actual class that returns some results
public class Bike implements DeliverFactory {
    @Override
    public String AboutMyTransport() {
        return "I am deliver and I deliver on bike";
    }

    @Override
    public String GoToDest(String dest) {
        return "I go to the dest "+dest+" around like 20 min";
    }
}
