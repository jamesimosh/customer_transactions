package com.example.customer_transactions.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column()
    private String accountNumber;

    @Column()
    private String serviceName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn()
    private Customer customer;

    private Double balance;

    @Column()
    private LocalDateTime createdAt;

    @Column()
    private LocalDateTime updateAt;

    @Column()
    private String createdBy;

    @Column()
    private String updatedBy;

    @Column(columnDefinition = "json")
    private String metaData;
}
