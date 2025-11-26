package org.example.sanalbahce.service;


import org.example.sanalbahce.entity.Bitki;
import org.example.sanalbahce.repository.BitkiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BitkiService {

    @Autowired
    private BitkiRepository bitkiRepository;

    public Bitki bitkiKaydet(Bitki bitki) {
        // Benzersizlik kontrolü
        if (bitkiRepository.existsByBitkiKodu(bitki.getBitkiKodu())) {
            throw new IllegalArgumentException("Hata: Bitki Kodu (" + bitki.getBitkiKodu() + ") zaten mevcut.");
        }

        return bitkiRepository.save(bitki);
    }

    public List<Bitki> tumBitkileriListele() {
        List<Bitki> bitkiler = bitkiRepository.findAll();

        // Sulama gecikme durumunu hesapla
        LocalDate bugun = LocalDate.now();
        for (Bitki bitki : bitkiler) {
            // Planlanan sulama tarihi bugünden önceyse, sulama gecikmiştir.
            boolean gecikmeVar = bitki.getSulamaTarihi().isBefore(bugun);
            bitki.setSulamaGeciktimi(gecikmeVar);
        }

        return bitkiler;
    }
}
