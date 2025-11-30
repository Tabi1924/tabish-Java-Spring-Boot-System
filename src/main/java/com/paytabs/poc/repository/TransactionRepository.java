
package com.paytabs.poc.repository; import org.springframework.data.jpa.repository.JpaRepository; import com.paytabs.poc.model.TransactionRecord; import java.util.List;
public interface TransactionRepository extends JpaRepository<TransactionRecord,Long>{ List<TransactionRecord> findByCardNumber(String cardNumber); }
