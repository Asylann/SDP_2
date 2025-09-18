package internal.deliver;

import internal.factory.DeliverFactory;

// This actual class that returns some results
public class OnFoot implements DeliverFactory {
    @Override
    public String AboutMyTransport() {
        return "I am deliver and I deliver on foot";
    }

    @Override
    public String GoToDest(String dest) {
        return "I go to the dest "+dest+" around like 40 min";
    }
}
