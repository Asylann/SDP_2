package internal.factory;

import internal.deliver.DeliverService;
import internal.deliver.OnFoot;

// Factory for creation of OnFoot deliver
public class OnFootFactory extends DeliverService {

    // returning a new OnFootDeliver
    @Override
    public DeliverFactory createDeliver() {
        return new OnFoot();
    }
}
