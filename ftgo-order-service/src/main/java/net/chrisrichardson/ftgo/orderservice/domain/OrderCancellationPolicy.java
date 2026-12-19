package net.chrisrichardson.ftgo.orderservice.domain;

import net.chrisrichardson.ftgo.orderservice.api.events.OrderState;

/**
 * Decides whether an order can be cancelled based on its state.
 */
public class OrderCancellationPolicy {

  private OrderCancellationPolicy() {
  }

  public static boolean isCancellable(OrderState state) {
    return state == OrderState.APPROVED;
  }

  public static void checkCancellable(Order order) {
    OrderState state = order.getState();
    if (!isCancellable(state)) {
      throw new IllegalStateException(
              String.format("Order %s cannot be cancelled in state %s", order.getId(), state));
    }
  }
}
