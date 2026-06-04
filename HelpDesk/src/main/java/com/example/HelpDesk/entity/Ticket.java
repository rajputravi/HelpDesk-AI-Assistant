package com.example.HelpDesk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="help_desk_tickets")
@Getter
@Setter
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private String summary;

    private Priority priority;

    @Column(unique = true)
    private String username;

    @Column(unique = true)
    private String email;

    private String description;

    private LocalDateTime createdOn;
    private LocalDateTime updateOn;

    private Status status;

    @PrePersist
    void preSave()
    {
       if(this.createdOn==null)
       {
           this.createdOn=LocalDateTime.now();
           this.updateOn=LocalDateTime.now();
       }
    }

    @PreUpdate
    void preUpdate()
    {
        this.updateOn=LocalDateTime.now();
    }


}
