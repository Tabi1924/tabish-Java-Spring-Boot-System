
package com.paytabs.poc.model;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity public class Card { @Id private String cardNumber; private String pinHash; private BigDecimal balance; private String ownerEmail; public Card(){} public Card(String cardNumber,String pinHash,BigDecimal balance,String ownerEmail){this.cardNumber=cardNumber;this.pinHash=pinHash;this.balance=balance;this.ownerEmail=ownerEmail;} public String getCardNumber(){return cardNumber;} public String getPinHash(){return pinHash;} public BigDecimal getBalance(){return balance;} public void setBalance(BigDecimal b){this.balance=b;} }
