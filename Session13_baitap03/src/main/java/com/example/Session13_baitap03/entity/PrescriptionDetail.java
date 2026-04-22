package com.example.Session13_baitap03.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prescription_details")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PrescriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // many detail thuộc về 1 prescription
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    private String medicineName;
    private Integer quantity;


}