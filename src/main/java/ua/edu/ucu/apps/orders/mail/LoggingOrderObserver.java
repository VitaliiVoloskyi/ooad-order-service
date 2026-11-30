package ua.edu.ucu.apps.orders.mail;

import java.io.PrintStream;
import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;

/** An observer of my own: writes a log line for every status change, without touching Order. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver(PrintStream out) {
        this.out = out;
    }

    public LoggingOrderObserver() {
        this(System.out);
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[order-log] order #%d -> %s (total %.2f)%n", order.getId(), status, order.calculateTotalPrice());
    }
}
