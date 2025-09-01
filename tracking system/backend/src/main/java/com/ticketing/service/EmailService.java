package com.ticketing.service;

import com.ticketing.entity.Ticket;
import com.ticketing.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    @Async
    public void sendTicketCreatedNotification(Ticket ticket) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(ticket.getOwner().getEmail());
            message.setSubject("Ticket Created - #" + ticket.getId());
            message.setText(String.format(
                "Hello %s,\n\n" +
                "Your ticket has been created successfully.\n\n" +
                "Ticket Details:\n" +
                "Subject: %s\n" +
                "Priority: %s\n" +
                "Status: %s\n" +
                "Created: %s\n\n" +
                "We will review your ticket and get back to you soon.\n\n" +
                "Best regards,\nTicketing System Team",
                ticket.getOwner().getUsername(),
                ticket.getSubject(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getCreatedAt()
            ));
            
            mailSender.send(message);
            logger.info("Ticket created notification sent to: {}", ticket.getOwner().getEmail());
        } catch (Exception e) {
            logger.error("Failed to send ticket created notification: {}", e.getMessage());
        }
    }
    
    @Async
    public void sendTicketAssignmentNotification(Ticket ticket) {
        try {
            if (ticket.getAssignee() != null) {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(fromEmail);
                message.setTo(ticket.getAssignee().getEmail());
                message.setSubject("Ticket Assigned - #" + ticket.getId());
                message.setText(String.format(
                    "Hello %s,\n\n" +
                    "A ticket has been assigned to you.\n\n" +
                    "Ticket Details:\n" +
                    "Subject: %s\n" +
                    "Priority: %s\n" +
                    "Status: %s\n" +
                    "Owner: %s\n" +
                    "Created: %s\n\n" +
                    "Please review and take appropriate action.\n\n" +
                    "Best regards,\nTicketing System Team",
                    ticket.getAssignee().getUsername(),
                    ticket.getSubject(),
                    ticket.getPriority(),
                    ticket.getStatus(),
                    ticket.getOwner().getUsername(),
                    ticket.getCreatedAt()
                ));
                
                mailSender.send(message);
                logger.info("Ticket assignment notification sent to: {}", ticket.getAssignee().getEmail());
            }
        } catch (Exception e) {
            logger.error("Failed to send ticket assignment notification: {}", e.getMessage());
        }
    }
    
    @Async
    public void sendTicketStatusChangeNotification(Ticket ticket) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(ticket.getOwner().getEmail());
            message.setSubject("Ticket Status Updated - #" + ticket.getId());
            message.setText(String.format(
                "Hello %s,\n\n" +
                "Your ticket status has been updated.\n\n" +
                "Ticket Details:\n" +
                "Subject: %s\n" +
                "New Status: %s\n" +
                "Priority: %s\n" +
                "Updated: %s\n\n" +
                "Current Status: %s\n\n" +
                "Best regards,\nTicketing System Team",
                ticket.getOwner().getUsername(),
                ticket.getSubject(),
                ticket.getStatus(),
                ticket.getPriority(),
                ticket.getUpdatedAt(),
                getStatusDescription(ticket.getStatus())
            ));
            
            mailSender.send(message);
            logger.info("Ticket status change notification sent to: {}", ticket.getOwner().getEmail());
        } catch (Exception e) {
            logger.error("Failed to send ticket status change notification: {}", e.getMessage());
        }
    }
    
    @Async
    public void sendTicketResolvedNotification(Ticket ticket) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(ticket.getOwner().getEmail());
            message.setSubject("Ticket Resolved - #" + ticket.getId());
            message.setText(String.format(
                "Hello %s,\n\n" +
                "Your ticket has been resolved.\n\n" +
                "Ticket Details:\n" +
                "Subject: %s\n" +
                "Status: %s\n" +
                "Resolved: %s\n\n" +
                "Please rate your experience with the resolution.\n\n" +
                "Best regards,\nTicketing System Team",
                ticket.getOwner().getUsername(),
                ticket.getSubject(),
                ticket.getStatus(),
                ticket.getResolvedAt()
            ));
            
            mailSender.send(message);
            logger.info("Ticket resolved notification sent to: {}", ticket.getOwner().getEmail());
        } catch (Exception e) {
            logger.error("Failed to send ticket resolved notification: {}", e.getMessage());
        }
    }
    
    private String getStatusDescription(Ticket.TicketStatus status) {
        switch (status) {
            case OPEN:
                return "Open - Your ticket is being reviewed";
            case IN_PROGRESS:
                return "In Progress - We are working on your ticket";
            case RESOLVED:
                return "Resolved - Your issue has been resolved";
            case CLOSED:
                return "Closed - Your ticket has been closed";
            default:
                return "Unknown status";
        }
    }
} 