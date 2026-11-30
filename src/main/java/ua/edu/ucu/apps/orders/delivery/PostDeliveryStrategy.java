package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by Ukrposhta: returns a tracking note that starts with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        return String.format("Ukrposhta: %d item(s), tracking 0500%09dUA",
                items.size(), NEXT_TRACKING.getAndIncrement());
    }
}
