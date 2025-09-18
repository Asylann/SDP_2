package cmd;

import internal.deliver.DeliverService;
import internal.factory.BikeFactory;
import internal.factory.CarFactory;
import internal.factory.OnFootFactory;

// Main usage example:
public class Main {
    public static void main(String[] args) {
        DeliverService deliverService;

        // OnFoot
        deliverService = new OnFootFactory();
        deliverService.planDeliver("Kabanbay batyra 47a");
        System.out.println();

        // Bike
        deliverService = new BikeFactory();
        deliverService.planDeliver("Mangilik El 47E");
        System.out.println();

        // Car
        deliverService = new CarFactory();
        deliverService.planDeliver("Uly dala 47B");
        System.out.println();
    }
}