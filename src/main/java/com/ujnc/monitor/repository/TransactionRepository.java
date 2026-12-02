package com.ujnc.monitor.repository;
import com.ujnc.monitor.domain.TransactionEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TransactionRepository extends JpaRepository<TransactionEvent,String> { List<TransactionEvent> findAllByOrderByCreatedAtDesc(); }