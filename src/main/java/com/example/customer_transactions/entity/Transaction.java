package com.example.customer_transactions.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "`customer_id`")
    @JoinColumn
    private Customer customer;

    private Double amount;

    @Column
    private String serviceTerminal;

    @Column
    private String initiatedBy;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updateAt;

    @Column
    private String createdBy;

    @Column
    private String updatedBy;

    @Column(columnDefinition = "json")
    private String moreDetails;
}