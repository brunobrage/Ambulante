package com.ambulante.marketplace.vendedor;

import com.ambulante.marketplace.user.User;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Vendedor {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    private User user;

    private String nome;

    private Double latitude;
    private Double longitude;
}