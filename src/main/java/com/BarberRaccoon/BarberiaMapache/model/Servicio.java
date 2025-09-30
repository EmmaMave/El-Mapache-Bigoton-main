package com.BarberRaccoon.BarberiaMapache.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="servicio")
public class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "id_servicio")
    private Long idServicio;

    @Column(nullable = false, length = 100)
    private String servicio;

    private String descripcion;

    @Column(nullable = false)
    private Double costo;

    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("servicio-citas")
    private List<Cita> citas;

}
