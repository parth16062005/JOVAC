package com.inspiralogix.quotedelivery.controller;

import com.inspiralogix.quotedelivery.dto.QuoteDTO;
import com.inspiralogix.quotedelivery.entity.Quote;
import com.inspiralogix.quotedelivery.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quotes")
@CrossOrigin(origins = "*")
public class QuoteController {

    @Autowired
    private QuoteService quoteService;

    // Get all quotes
    @GetMapping
    public ResponseEntity<List<Quote>> getAllQuotes() {
        return ResponseEntity.ok(quoteService.getAllQuotes());
    }

    // Get quote by ID
    @GetMapping("/{id}")
    public ResponseEntity<Quote> getQuoteById(@PathVariable Long id) {
        return quoteService.getQuoteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get random quote
    @GetMapping("/random")
    public ResponseEntity<Quote> getRandomQuote() {
        Quote quote = quoteService.getRandomQuote();
        if (quote != null) {
            return ResponseEntity.ok(quote);
        }
        return ResponseEntity.notFound().build();
    }

    // Get quotes by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Quote>> getQuotesByCategory(@PathVariable String category) {
        return ResponseEntity.ok(quoteService.getQuotesByCategory(category));
    }

    // Get random quote by category
    @GetMapping("/random/category/{category}")
    public ResponseEntity<Quote> getRandomQuoteByCategory(@PathVariable String category) {
        Quote quote = quoteService.getRandomQuoteByCategory(category);
        if (quote != null) {
            return ResponseEntity.ok(quote);
        }
        return ResponseEntity.notFound().build();
    }

    // Get top liked quotes
    @GetMapping("/top")
    public ResponseEntity<List<Quote>> getTopLikedQuotes() {
        return ResponseEntity.ok(quoteService.getTopLikedQuotes());
    }

    // Create new quote
    @PostMapping
    public ResponseEntity<Quote> createQuote(@RequestBody QuoteDTO quoteDTO) {
        Quote quote = quoteService.createQuote(quoteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(quote);
    }

    // Update quote
    @PutMapping("/{id}")
    public ResponseEntity<Quote> updateQuote(@PathVariable Long id, @RequestBody QuoteDTO quoteDTO) {
        try {
            Quote quote = quoteService.updateQuote(id, quoteDTO);
            return ResponseEntity.ok(quote);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Like quote
    @PutMapping("/{id}/like")
    public ResponseEntity<Quote> likeQuote(@PathVariable Long id) {
        try {
            Quote quote = quoteService.likeQuote(id);
            return ResponseEntity.ok(quote);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete quote
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuote(@PathVariable Long id) {
        quoteService.deleteQuote(id);
        return ResponseEntity.noContent().build();
    }
}