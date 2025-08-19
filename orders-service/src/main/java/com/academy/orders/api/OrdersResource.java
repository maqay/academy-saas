package com.academy.orders.api;
import com.academy.common.dto.*;
import com.academy.common.events.*;
import com.academy.orders.entity.Order;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class OrdersResource {

  @Inject @Channel("order-created") Emitter<OrderCreatedEvent> orderCreated;
  @Inject @Channel("payment-events") Emitter<PaymentProcessedEvent> paymentsOut;

  @POST @RolesAllowed({"STUDENT","INSTRUCTOR","ADMIN"}) @Transactional
  public OrderView create(CreateOrderRequest req, @jakarta.ws.rs.core.Context jakarta.ws.rs.core.SecurityContext ctx){
    // NOTE (Week 1 simplification): userId and amount are placeholders.
    var existing = Order.find("idempotencyKey", req.idempotencyKey()).firstResult();
    if(existing!=null) return toView((Order)existing);

    var o = new Order();
    o.userId = UUID.randomUUID(); // TODO Week 2: get from JWT 'sub' claim
    o.courseId = req.courseId();
    o.amount = new BigDecimal("0.00"); // TODO Week 2: read from courses.price
    o.status = "PENDING";
    o.idempotencyKey = req.idempotencyKey();
    o.persist();

    orderCreated.send(new OrderCreatedEvent(o.id, o.userId, o.courseId, o.amount, o.idempotencyKey));
    return toView(o);
  }

  @POST @Path("/{id}/pay") @RolesAllowed({"STUDENT","INSTRUCTOR","ADMIN"}) @Transactional
  public Map<String,Object> pay(@PathParam("id") UUID id){
    Order o = Order.findById(id); if(o==null) throw new NotFoundException();
    o.status = "APPROVED"; // Simulated payment for Week 1
    paymentsOut.send(new PaymentProcessedEvent(o.id, o.status));
    return Map.of("orderId", o.id, "status", o.status);
  }

  @GET @Path("/{id}") public OrderView get(@PathParam("id") UUID id){
    Order o = Order.findById(id); if(o==null) throw new NotFoundException(); return toView(o);
  }

  private static OrderView toView(Order o){
    return new OrderView(o.id, o.userId, o.courseId, o.amount, o.status, o.idempotencyKey);
  }
}
