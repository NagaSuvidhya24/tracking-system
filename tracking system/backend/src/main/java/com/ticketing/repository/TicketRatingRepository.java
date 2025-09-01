package com.ticketing.repository;

import com.ticketing.entity.TicketRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRatingRepository extends JpaRepository<TicketRating, Long> {
    
    Optional<TicketRating> findByTicketId(Long ticketId);
    
    List<TicketRating> findByUserId(Long userId);
    
    List<TicketRating> findByRating(Integer rating);
    
    @Query("SELECT AVG(tr.rating) FROM TicketRating tr")
    Double getAverageRating();
    
    @Query("SELECT COUNT(tr) FROM TicketRating tr WHERE tr.rating = :rating")
    Long countByRating(@Param("rating") Integer rating);
    
    @Query("SELECT tr FROM TicketRating tr WHERE tr.rating >= :minRating ORDER BY tr.createdAt DESC")
    List<TicketRating> findByMinRating(@Param("minRating") Integer minRating);
} 