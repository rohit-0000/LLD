package factories;

import models.DeliveryOrder;
import models.Order;

public class DeliveryOrderType implements OrderType {
    String userAddress;
    public DeliveryOrderType(String userAddress){
        this.userAddress = userAddress;
    }
    @Override
    public Order order(){
        DeliveryOrder deliveryOrder = new DeliveryOrder();
        deliveryOrder.setUserAddress(userAddress);
        return deliveryOrder;
    }
}
