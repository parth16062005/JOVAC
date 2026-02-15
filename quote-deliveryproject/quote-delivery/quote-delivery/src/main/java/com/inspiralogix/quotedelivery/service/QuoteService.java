package com.inspiralogix.quotedelivery.service;

import com.inspiralogix.quotedelivery.dto.QuoteDTO;
import com.inspiralogix.quotedelivery.entity.Quote;
import com.inspiralogix.quotedelivery.repository.QuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class QuoteService {

    @Autowired
    private QuoteRepository quoteRepository;

    // Get all quotes
    public List<Quote> getAllQuotes() {
        return quoteRepository.findAll();
    }

    // Get quote by ID
    public Optional<Quote> getQuoteById(Long id) {
        return quoteRepository.findById(id);
    }

    // Get random quote
    public Quote getRandomQuote() {
        return quoteRepository.findRandomQuote();
    }

    // Get quotes by category
    public List<Quote> getQuotesByCategory(String category) {
        return quoteRepository.findByCategory(category);
    }

    // Get random quote by category
    public Quote getRandomQuoteByCategory(String category) {
        return quoteRepository.findRandomQuoteByCategory(category);
    }

    // Get top liked quotes
    public List<Quote> getTopLikedQuotes() {
        return quoteRepository.findTop10ByOrderByLikesCountDesc();
    }

    // Create new quote
    public Quote createQuote(QuoteDTO quoteDTO) {
        Quote quote = new Quote();
        quote.setText(quoteDTO.getText());
        quote.setAuthor(quoteDTO.getAuthor());
        quote.setCategory(quoteDTO.getCategory());
        return quoteRepository.save(quote);
    }

    // Update quote
    public Quote updateQuote(Long id, QuoteDTO quoteDTO) {
        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quote not found"));
        quote.setText(quoteDTO.getText());
        quote.setAuthor(quoteDTO.getAuthor());
        quote.setCategory(quoteDTO.getCategory());
        return quoteRepository.save(quote);
    }

    // Like quote
    public Quote likeQuote(Long id) {
        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quote not found"));
        quote.setLikesCount(quote.getLikesCount() + 1);
        return quoteRepository.save(quote);
    }

    // Delete quote
    public void deleteQuote(Long id) {
        quoteRepository.deleteById(id);
    }
}