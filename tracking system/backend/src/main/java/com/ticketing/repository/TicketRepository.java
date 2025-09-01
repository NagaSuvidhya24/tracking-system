package com.ticketing.repository;

import com.ticketing.entity.Priority;
import com.ticketing.entity.Ticket;
import com.ticketing.entity.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    List<Ticket> findByOwnerId(Long ownerId);
    
    List<Ticket> findByAssigneeId(Long assigneeId);
    
    List<Ticket> findByStatus(TicketStatus status);
    
    List<Ticket> findByPriority(Priority priority);
    
    List<Ticket> findByOwnerIdAndStatus(Long ownerId, TicketStatus status);
    
    List<Ticket> findByAssigneeIdAndStatus(Long assigneeId, TicketStatus status);
    
    @Query("SELECT t FROM Ticket t WHERE t.owner.id = :userId OR t.assignee.id = :userId")
    List<Ticket> findByUserInvolved(@Param("userId") Long userId);
    
    @Query("SELECT t FROM Ticket t WHERE t.createdAt >= :startDate AND t.createdAt <= :endDate")
    List<Ticket> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT t FROM Ticket t WHERE " +
           "(:subject IS NULL OR t.subject LIKE %:subject%) AND " +
           "(:status IS NULL OR t.status = :status) AND " +
           "(:priority IS NULL OR t.priority = :priority) AND " +
           "(:ownerId IS NULL OR t.owner.id = :ownerId) AND " +
           "(:assigneeId IS NULL OR t.assignee.id = :assigneeId)")
    Page<Ticket> searchTickets(
            @Param("subject") String subject,
            @Param("status") TicketStatus status,
            @Param("priority") Priority priority,
            @Param("ownerId") Long ownerId,
            @Param("assigneeId") Long assigneeId,
            Pageable pageable);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.status = :status")
    Long countByStatus(@Param("status") TicketStatus status);
    
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.priority = :priority")
    Long countByPriority(@Param("priority") Priority priority);
    
    @Query("SELECT t FROM Ticket t WHERE t.status IN ('OPEN', 'IN_PROGRESS') ORDER BY " +
           "CASE t.priority " +
           "WHEN 'URGENT' THEN 1 " +
           "WHEN 'HIGH' THEN 2 " +
           "WHEN 'MEDIUM' THEN 3 " +
           "WHEN 'LOW' THEN 4 " +
           "END, t.createdAt ASC")
    List<Ticket> findOpenTicketsOrderedByPriority();
} 