package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by DHL courier: returns a tracking note that starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        return String.format("DHL Express: %d item(s), tracking DHL%010d",
                items.size(), NEXT_TRACKING.getAndIncrement());
    }
}
