package factories;

import models.Order;
import models.PickupOrder;

public class PickUpOrderType implements OrderType {
    private String restaurantAddress;
    public PickUpOrderType(String restaurantAddress){
        this.restaurantAddress=restaurantAddress;
    }
    @Override
    public Order order(){
        PickupOrder pickupOrder = new PickupOrder();
        pickupOrder.setRestaurantAddress(restaurantAddress);
        return pickupOrder;
    }
}
