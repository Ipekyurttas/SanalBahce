package org.example.sanalbahce.controller;

import org.example.sanalbahce.entity.Bitki;
import org.example.sanalbahce.service.BitkiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bitkiler")
public class BitkiController {

    @Autowired
    private BitkiService bitkiService;

    @PostMapping
    public ResponseEntity<?> bitkiEkle(@RequestBody Bitki bitki) {
        try {
            Bitki yeniBitki = bitkiService.bitkiKaydet(bitki);
            return new ResponseEntity<>(yeniBitki, HttpStatus.CREATED); // 201
        } catch (IllegalArgumentException e) {
            // Bitki Kodu zaten varsa 400 Bad Request
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST); // 400
        }
    }

    @GetMapping
    public ResponseEntity<List<Bitki>> tumBitkileriGetir() {
        List<Bitki> bitkiler = bitkiService.tumBitkileriListele();
        return new ResponseEntity<>(bitkiler, HttpStatus.OK); // 200
    }
}