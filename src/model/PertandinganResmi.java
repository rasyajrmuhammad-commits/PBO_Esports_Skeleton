package model;

import exception.DataTidakValidException;
import java.time.LocalDate;

public class PertandinganResmi extends Pertandingan {

    private static final double BOBOT_ANALISIS = 1.0;

    private String namaTurnamen;

    public PertandinganResmi(String idPertandingan, LocalDate tanggal, String namaTimA,
            String namaTimB, String namaTurnamen) throws DataTidakValidException {
        super(idPertandingan, tanggal, namaTimA, namaTimB);
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double getBobotAnalisis() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String buatRingkasan() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
