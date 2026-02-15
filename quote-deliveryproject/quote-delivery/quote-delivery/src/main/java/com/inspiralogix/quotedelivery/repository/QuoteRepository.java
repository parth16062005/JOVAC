package com.inspiralogix.quotedelivery.repository;

import com.inspiralogix.quotedelivery.entity.Quote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuoteRepository extends JpaRepository<Quote, Long> {

    List<Quote> findByCategory(String category);

    @Query(value = "SELECT * FROM quotes ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Quote findRandomQuote();

    @Query(value = "SELECT * FROM quotes WHERE category = ?1 ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Quote findRandomQuoteByCategory(String category);

    List<Quote> findTop10ByOrderByLikesCountDesc();
}