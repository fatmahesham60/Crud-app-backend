package com.example.crud_form.repository;

import com.example.crud_form.entity.CountrySequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CountrySequenceRepository extends JpaRepository<CountrySequence, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT cs FROM CountrySequence cs WHERE cs.countryCode = :code")
    Optional<CountrySequence> findByCountryCodeForUpdate(@Param("code") String code);
}
