package com.ticketing.service;

import com.ticketing.dto.TicketDto;
import com.ticketing.entity.*;
import com.ticketing.repository.TicketRepository;
import com.ticketing.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EmailService emailService;
    
    public List<TicketDto> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public Optional<TicketDto> getTicketById(Long id) {
        return ticketRepository.findById(id)
                .map(this::convertToDto);
    }
    
    public List<TicketDto> getTicketsByOwner(Long ownerId) {
        return ticketRepository.findByOwnerId(ownerId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByAssignee(Long assigneeId) {
        return ticketRepository.findByAssigneeId(assigneeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByPriority(Priority priority) {
        return ticketRepository.findByPriority(priority).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByOwnerAndStatus(Long ownerId, TicketStatus status) {
        return ticketRepository.findByOwnerIdAndStatus(ownerId, status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByAssigneeAndStatus(Long assigneeId, TicketStatus status) {
        return ticketRepository.findByAssigneeIdAndStatus(assigneeId, status).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByUserInvolved(Long userId) {
        return ticketRepository.findByUserInvolved(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TicketDto> getTicketsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return ticketRepository.findByDateRange(startDate, endDate).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public Page<TicketDto> searchTickets(String subject, TicketStatus status, Priority priority, 
                                        Long ownerId, Long assigneeId, Pageable pageable) {
        return ticketRepository.searchTickets(subject, status, priority, ownerId, assigneeId, pageable)
                .map(this::convertToDto);
    }
    
    public List<TicketDto> getOpenTicketsOrderedByPriority() {
        return ticketRepository.findOpenTicketsOrderedByPriority().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public TicketDto createTicket(TicketDto ticketDto, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        
        Ticket ticket = new Ticket();
        ticket.setSubject(ticketDto.getSubject());
        ticket.setDescription(ticketDto.getDescription());
        ticket.setPriority(ticketDto.getPriority() != null ? ticketDto.getPriority() : Priority.MEDIUM);
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setOwner(owner);
        
        Ticket savedTicket = ticketRepository.save(ticket);
        
        // Send notification email
        emailService.sendTicketCreatedNotification(savedTicket);
        
        return convertToDto(savedTicket);
    }
    
    public TicketDto updateTicket(Long id, TicketDto ticketDto) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        if (ticketDto.getSubject() != null) {
            ticket.setSubject(ticketDto.getSubject());
        }
        
        if (ticketDto.getDescription() != null) {
            ticket.setDescription(ticketDto.getDescription());
        }
        
        if (ticketDto.getPriority() != null) {
            ticket.setPriority(ticketDto.getPriority());
        }
        
        if (ticketDto.getStatus() != null) {
            ticket.setStatus(ticketDto.getStatus());
            
            // Send status change notification
            emailService.sendTicketStatusChangeNotification(ticket);
        }
        
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToDto(updatedTicket);
    }
    
    public TicketDto assignTicket(Long ticketId, Long assigneeId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new RuntimeException("Assignee not found"));
        
        ticket.setAssignee(assignee);
        ticket.setStatus(TicketStatus.IN_PROGRESS);
        
        Ticket updatedTicket = ticketRepository.save(ticket);
        
        // Send assignment notification
        emailService.sendTicketAssignmentNotification(updatedTicket);
        
        return convertToDto(updatedTicket);
    }
    
    public TicketDto changeTicketStatus(Long ticketId, TicketStatus newStatus) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        ticket.setStatus(newStatus);
        
        Ticket updatedTicket = ticketRepository.save(ticket);
        
        // Send status change notification
        emailService.sendTicketStatusChangeNotification(updatedTicket);
        
        return convertToDto(updatedTicket);
    }
    
    public void deleteTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        ticketRepository.delete(ticket);
    }
    
    public Long getTicketCountByStatus(TicketStatus status) {
        return ticketRepository.countByStatus(status);
    }
    
    public Long getTicketCountByPriority(Priority priority) {
        return ticketRepository.countByPriority(priority);
    }
    
    private TicketDto convertToDto(Ticket ticket) {
        TicketDto dto = new TicketDto();
        dto.setId(ticket.getId());
        dto.setSubject(ticket.getSubject());
        dto.setDescription(ticket.getDescription());
        dto.setStatus(ticket.getStatus());
        dto.setPriority(ticket.getPriority());
        dto.setOwnerId(ticket.getOwner().getId());
        dto.setOwnerName(ticket.getOwner().getUsername());
        
        if (ticket.getAssignee() != null) {
            dto.setAssigneeId(ticket.getAssignee().getId());
            dto.setAssigneeName(ticket.getAssignee().getUsername());
        }
        
        dto.setCreatedAt(ticket.getCreatedAt());
        dto.setUpdatedAt(ticket.getUpdatedAt());
        dto.setResolvedAt(ticket.getResolvedAt());
        dto.setClosedAt(ticket.getClosedAt());
        
        return dto;
    }
} 