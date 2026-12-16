package model;

import capability.DapatDiringkas;
import exception.DataTidakValidException;

public class Pelatih extends AnggotaTim {

    private String jabatan;

    public Pelatih(String idAnggota, String nama, String jabatan)
            throws DataTidakValidException {
        super(idAnggota, nama);
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String tinjau(DapatDiringkas objek) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String buatRingkasan() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
