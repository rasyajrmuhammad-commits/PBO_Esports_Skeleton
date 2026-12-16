package model;

import exception.DataTidakValidException;
import java.util.ArrayList;
import java.util.List;

public class Pemain extends AnggotaTim {

    private String nickname;
    private String role;
    private boolean pemainInti;
    private List<StatistikPemain> riwayatStatistik = new ArrayList<>();

    public Pemain(String idAnggota, String nama, String nickname, String role)
            throws DataTidakValidException {
        super(idAnggota, nama);
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void ubahRole(String roleBaru) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void setPemainInti(boolean pemainInti) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public StatistikPemain catatStatistik(Pertandingan pertandingan, int kill, int death,
            int assist, int totalDamage) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<StatistikPemain> getRiwayatStatistik() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String lihatProfil() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String lihatStatistik() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String buatRingkasan() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
