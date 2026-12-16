package controller;

import capability.DapatDiringkas;
import exception.DataTidakCukupException;
import exception.DataTidakValidException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.AnggotaTim;
import model.Pemain;
import model.Pertandingan;
import model.StatistikPemain;
import strategy.StrategiPenilaian;

public class PengelolaEsports {

    private Map<String, String> daftarTim = new LinkedHashMap<>();
    private List<AnggotaTim> daftarAnggota = new ArrayList<>();
    private List<Pertandingan> daftarPertandingan = new ArrayList<>();

    public void daftarkanTim(String namaTim, String game) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void tambahAnggota(String namaTim, AnggotaTim anggota)
            throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void hapusAnggota(String namaTim, AnggotaTim anggota)
            throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void jadwalkanPertandingan(Pertandingan pertandingan)
            throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String analisisPemain(Pemain pemain, int jumlahPertandingan,
            StrategiPenilaian strategi)
            throws DataTidakValidException, DataTidakCukupException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String buatLaporanRingkas(List<DapatDiringkas> daftar)
            throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Map<String, String> getDaftarTim() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<AnggotaTim> getDaftarAnggota() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Pertandingan> getDaftarPertandingan() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    private double hitungSkorRataRata(List<StatistikPemain> data,
            StrategiPenilaian strategi) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    private String tentukanKategori(double rataRata) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    private String susunRekomendasi(String kategori) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
