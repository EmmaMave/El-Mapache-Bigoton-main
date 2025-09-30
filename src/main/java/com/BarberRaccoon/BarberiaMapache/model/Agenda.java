package com.BarberRaccoon.BarberiaMapache.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="agenda")
public class Agenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_agenda")
    private Long idAgenda;

    @Column(nullable = false)
    private int anio;

    @Column(nullable = false)
    private int mes;

    @OneToOne(mappedBy = "agenda", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference("agenda-cita")
    private Cita cita;

}
