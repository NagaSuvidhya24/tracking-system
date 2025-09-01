package com.ticketing.repository;

import com.ticketing.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    List<Comment> findByTicketIdOrderByCreatedAtAsc(Long ticketId);
    
    List<Comment> findByTicketIdAndIsInternalFalseOrderByCreatedAtAsc(Long ticketId);
    
    List<Comment> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    @Query("SELECT c FROM Comment c WHERE c.ticket.id = :ticketId ORDER BY c.createdAt ASC")
    List<Comment> findAllCommentsForTicket(@Param("ticketId") Long ticketId);
    
    @Query("SELECT COUNT(c) FROM Comment c WHERE c.ticket.id = :ticketId")
    Long countCommentsByTicketId(@Param("ticketId") Long ticketId);
} 