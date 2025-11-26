package org.example.sanalbahce.repository;


import org.example.sanalbahce.entity.Bitki;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BitkiRepository extends JpaRepository<Bitki, Long> {

    // Bitki Kodu benzersizlik kontrolü için
    boolean existsByBitkiKodu(String bitkiKodu);
}