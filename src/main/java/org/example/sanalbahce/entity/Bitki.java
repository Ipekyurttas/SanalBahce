package org.example.sanalbahce.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bitki")
public class Bitki {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bitki_kodu", unique = true, nullable = false)
    private String bitkiKodu;

    @Column(name = "bitki_turu", nullable = false)
    private String bitkiTuru;

    @Column(name = "dikim_tarihi", nullable = false)
    private LocalDate dikimTarihi;

    @Column(name = "sulama_tarihi", nullable = false)
    private LocalDate sulamaTarihi;

    @Column(name = "sulama_miktari_lt")
    private Double sulamaMiktariLt;

    // Sulama tarihi geçmiş mi kontrolü için geçici alan (Veritabanında tutulmaz)
    @Transient
    private Boolean sulamaGeciktimi;

    // ----------------------------------------------------
    // Lombok kaldırıldığı için zorunlu eklenen metotlar
    // ----------------------------------------------------

    // Varsayılan (no-arg) kurucu metot (JPA için zorunludur)
    public Bitki() {
    }

    // Tüm alanları içeren kurucu metot (isteğe bağlı, kolaylık sağlar)
    public Bitki(String bitkiKodu, String bitkiTuru, LocalDate dikimTarihi, LocalDate sulamaTarihi, Double sulamaMiktariLt) {
        this.bitkiKodu = bitkiKodu;
        this.bitkiTuru = bitkiTuru;
        this.dikimTarihi = dikimTarihi;
        this.sulamaTarihi = sulamaTarihi;
        this.sulamaMiktariLt = sulamaMiktariLt;
    }

    // GETTER METOTLARI
    public Long getId() {
        return id;
    }

    public String getBitkiKodu() {
        return bitkiKodu;
    }

    public String getBitkiTuru() {
        return bitkiTuru;
    }

    public LocalDate getDikimTarihi() {
        return dikimTarihi;
    }

    public LocalDate getSulamaTarihi() {
        return sulamaTarihi;
    }

    public Double getSulamaMiktariLt() {
        return sulamaMiktariLt;
    }

    public Boolean getSulamaGeciktimi() {
        return sulamaGeciktimi;
    }

    // SETTER METOTLARI
    public void setId(Long id) {
        this.id = id;
    }

    public void setBitkiKodu(String bitkiKodu) {
        this.bitkiKodu = bitkiKodu;
    }

    public void setBitkiTuru(String bitkiTuru) {
        this.bitkiTuru = bitkiTuru;
    }

    public void setDikimTarihi(LocalDate dikimTarihi) {
        this.dikimTarihi = dikimTarihi;
    }

    public void setSulamaTarihi(LocalDate sulamaTarihi) {
        this.sulamaTarihi = sulamaTarihi;
    }

    public void setSulamaMiktariLt(Double sulamaMiktariLt) {
        this.sulamaMiktariLt = sulamaMiktariLt;
    }

    public void setSulamaGeciktimi(Boolean sulamaGeciktimi) {
        this.sulamaGeciktimi = sulamaGeciktimi;
    }
}