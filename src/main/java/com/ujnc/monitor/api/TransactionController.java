package com.ujnc.monitor.api;
import com.ujnc.monitor.domain.TransactionEvent;
import com.ujnc.monitor.repository.TransactionRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
 private final KafkaTemplate<String,TransactionEvent> kafka;
 private final TransactionRepository repository;
 public TransactionController(KafkaTemplate<String,TransactionEvent> kafka,TransactionRepository repository){this.kafka=kafka;this.repository=repository;}
 @PostMapping public TransactionEvent publish(@RequestBody Request request){ if(request.amount()<=0) throw new IllegalArgumentException("amount must be positive"); TransactionEvent event=new TransactionEvent(null,request.customerId(),request.amount(),request.currency()==null?"USD":request.currency()); kafka.send("transactions",event.getId(),event); return event; }
 @GetMapping public List<TransactionEvent> list(){return repository.findAllByOrderByCreatedAtDesc();}
 public record Request(String customerId,double amount,String currency){}
}