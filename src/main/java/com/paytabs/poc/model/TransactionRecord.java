
package com.paytabs.poc.model;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity public class TransactionRecord { @Id @GeneratedValue private Long id; private String cardNumber; private String type; private BigDecimal amount; private String status; private String reason; private LocalDateTime timestamp = LocalDateTime.now(); public TransactionRecord(){} public TransactionRecord(String cardNumber,String type,BigDecimal amount,String status,String reason){this.cardNumber=cardNumber;this.type=type;this.amount=amount;this.status=status;this.reason=reason;} }
