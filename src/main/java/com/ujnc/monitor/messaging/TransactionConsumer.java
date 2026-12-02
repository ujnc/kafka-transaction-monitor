package com.ujnc.monitor.messaging;
import com.ujnc.monitor.domain.TransactionEvent;
import com.ujnc.monitor.repository.TransactionRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
public class TransactionConsumer {
 private final TransactionRepository repository;
 public TransactionConsumer(TransactionRepository repository){this.repository=repository;}
 @KafkaListener(topics="transactions",groupId="transaction-monitor")
 public void consume(TransactionEvent event){ event.review(5000.00); repository.save(event); }
}