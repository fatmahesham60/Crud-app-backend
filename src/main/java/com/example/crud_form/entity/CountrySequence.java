package com.example.crud_form.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "country_sequence")
public class CountrySequence {

    @Id
    @Column(name = "country_code", length = 3)
    private String countryCode;

    @Column(name = "last_number", nullable = false)
    private int lastNumber;
}
