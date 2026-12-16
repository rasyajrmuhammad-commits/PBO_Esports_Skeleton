package model;

import capability.DapatDiringkas;
import exception.DataTidakValidException;

public abstract class AnggotaTim implements DapatDiringkas {

    private final String idAnggota;
    private String nama;
    private String namaTim;

    protected AnggotaTim(String idAnggota, String nama) throws DataTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getIdAnggota() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getNama() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getNamaTim() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void setNamaTim(String namaTim) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public abstract String buatRingkasan();
}
