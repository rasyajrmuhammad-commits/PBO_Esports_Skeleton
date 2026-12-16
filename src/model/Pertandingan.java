package model;

import capability.DapatDiringkas;
import exception.DataTidakValidException;
import java.time.LocalDate;

public abstract class Pertandingan implements DapatDiringkas {

    private final String idPertandingan;
    private LocalDate tanggal;
    private String namaTimA;
    private String namaTimB;
    private int skorTimA;
    private int skorTimB;
    private boolean selesai;

    protected Pertandingan(String idPertandingan, LocalDate tanggal, String namaTimA,
            String namaTimB) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void inputSkor(int skorTimA, int skorTimB) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String tentukanPemenang() throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String tampilkanHasil() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean isSelesai() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean melibatkanTim(String namaTim) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public LocalDate getTanggal() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public abstract double getBobotAnalisis();

    @Override
    public abstract String buatRingkasan();
}
