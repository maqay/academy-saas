package com.academy.courses.consumers;
import com.academy.common.events.PaymentProcessedEvent;
import com.academy.courses.entity.Enrollment;
import io.smallrye.reactive.messaging.annotations.Blocking;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.UUID;

@ApplicationScoped
public class PaymentConsumer {
  @Incoming("payment-events") @Blocking @Transactional
  public void onPayment(PaymentProcessedEvent evt){
    if("APPROVED".equals(evt.status())){
      // TODO (Week 2): Enrich event with userId & courseId and create Enrollment here.
      // Example (once enriched):
      // var e = new Enrollment(); e.userId = userId; e.courseId = courseId; e.persist();
    }
  }
}
