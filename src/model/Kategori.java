/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author REZANUR AZIZAH
 */
public class Kategori {
    private int idKategori;
    private String kodeKategori;
    private String namaKategori;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(int idKategori, String kodeKategori, String namaKategori, String keterangan) {
        this.idKategori = idKategori;
        this.kodeKategori = kodeKategori;
        this.namaKategori = namaKategori;
        this.keterangan = keterangan;
    }

    public Kategori(String kodeKategori, String namaKategori, String keterangan) {
        this.kodeKategori = kodeKategori;
        this.namaKategori = namaKategori;
        this.keterangan = keterangan;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public String getKodeKategori() {
        return kodeKategori;
    }

    public void setKodeKategori(String kodeKategori) {
        this.kodeKategori = kodeKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    @Override
    public String toString() {
        return kodeKategori + " - " + namaKategori;
    }
}