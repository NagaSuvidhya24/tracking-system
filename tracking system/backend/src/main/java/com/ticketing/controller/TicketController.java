package com.ticketing.controller;

import com.ticketing.dto.TicketDto;
import com.ticketing.entity.Priority;
import com.ticketing.entity.TicketStatus;
import com.ticketing.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TicketController {
    
    @Autowired
    private TicketService ticketService;
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<List<TicketDto>> getAllTickets() {
        List<TicketDto> tickets = ticketService.getAllTickets();
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/my-tickets")
    public ResponseEntity<List<TicketDto>> getMyTickets() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        // In a real implementation, you'd get the user ID from the username
        // For now, we'll use a placeholder
        Long userId = 1L; // This should be retrieved from the user service
        
        List<TicketDto> tickets = ticketService.getTicketsByOwner(userId);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/assigned-to-me")
    @PreAuthorize("hasRole('SUPPORT_AGENT') or hasRole('ADMIN')")
    public ResponseEntity<List<TicketDto>> getTicketsAssignedToMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        // In a real implementation, you'd get the user ID from the username
        Long userId = 1L; // This should be retrieved from the user service
        
        List<TicketDto> tickets = ticketService.getTicketsByAssignee(userId);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<List<TicketDto>> getTicketsByStatus(@PathVariable TicketStatus status) {
        List<TicketDto> tickets = ticketService.getTicketsByStatus(status);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/priority/{priority}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<List<TicketDto>> getTicketsByPriority(@PathVariable Priority priority) {
        List<TicketDto> tickets = ticketService.getTicketsByPriority(priority);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<Page<TicketDto>> searchTickets(
            @RequestParam(required = false) String subject,
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) Long assigneeId,
            Pageable pageable) {
        
        Page<TicketDto> tickets = ticketService.searchTickets(subject, status, priority, ownerId, assigneeId, pageable);
        return ResponseEntity.ok(tickets);
    }
    
    @GetMapping("/open-priority")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<List<TicketDto>> getOpenTicketsOrderedByPriority() {
        List<TicketDto> tickets = ticketService.getOpenTicketsOrderedByPriority();
        return ResponseEntity.ok(tickets);
    }
    
    @PostMapping
    public ResponseEntity<TicketDto> createTicket(@Valid @RequestBody TicketDto ticketDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        // In a real implementation, you'd get the user ID from the username
        Long userId = 1L; // This should be retrieved from the user service
        
        TicketDto createdTicket = ticketService.createTicket(ticketDto, userId);
        return ResponseEntity.ok(createdTicket);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TicketDto> updateTicket(@PathVariable Long id, @Valid @RequestBody TicketDto ticketDto) {
        TicketDto updatedTicket = ticketService.updateTicket(id, ticketDto);
        return ResponseEntity.ok(updatedTicket);
    }
    
    @PutMapping("/{id}/assign/{assigneeId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<TicketDto> assignTicket(@PathVariable Long id, @PathVariable Long assigneeId) {
        TicketDto updatedTicket = ticketService.assignTicket(id, assigneeId);
        return ResponseEntity.ok(updatedTicket);
    }
    
    @PutMapping("/{id}/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<TicketDto> changeTicketStatus(@PathVariable Long id, @PathVariable TicketStatus status) {
        TicketDto updatedTicket = ticketService.changeTicketStatus(id, status);
        return ResponseEntity.ok(updatedTicket);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/stats/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<Long> getTicketCountByStatus(@PathVariable TicketStatus status) {
        Long count = ticketService.getTicketCountByStatus(status);
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/priority/{priority}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPPORT_AGENT')")
    public ResponseEntity<Long> getTicketCountByPriority(@PathVariable Priority priority) {
        Long count = ticketService.getTicketCountByPriority(priority);
        return ResponseEntity.ok(count);
    }
} 