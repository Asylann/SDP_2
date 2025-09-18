package internal.deliver;


import internal.factory.DeliverFactory;
// abstract class responsible for parenting and give subclasses it`s methods
public abstract class DeliverService{
    public abstract DeliverFactory createDeliver();

    public void planDeliver(String dest) {
        DeliverFactory deliver = createDeliver();
        System.out.println(deliver.AboutMyTransport());
        System.out.println(deliver.GoToDest(dest));
    }
}
