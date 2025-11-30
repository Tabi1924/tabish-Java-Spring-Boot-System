
package com.paytabs.poc.repository; import org.springframework.data.jpa.repository.JpaRepository; import com.paytabs.poc.model.Card;
public interface CardRepository extends JpaRepository<Card,String> {}
