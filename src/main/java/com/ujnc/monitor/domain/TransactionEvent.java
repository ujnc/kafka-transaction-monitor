package com.ujnc.monitor.domain;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
@Entity
@Table(name="transaction_events")
public class TransactionEvent {
 @Id private String id;
 private String customerId;
 private double amount;
 private String currency;
 private String status;
 private String flagReason;
 private Instant createdAt;
 protected TransactionEvent() {}
 public TransactionEvent(String id,String customerId,double amount,String currency) { this.id=id==null?UUID.randomUUID().toString():id; this.customerId=customerId; this.amount=amount; this.currency=currency; this.createdAt=Instant.now(); this.status="RECEIVED"; }
 public String getId(){return id;} public String getCustomerId(){return customerId;} public double getAmount(){return amount;} public String getCurrency(){return currency;} public String getStatus(){return status;} public String getFlagReason(){return flagReason;} public Instant getCreatedAt(){return createdAt;}
 public void review(double threshold){ if(amount>=threshold){status="FLAGGED";flagReason="Amount meets or exceeds demo review threshold";}else{status="APPROVED";} }
}