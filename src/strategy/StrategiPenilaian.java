package strategy;

import model.StatistikPemain;

@FunctionalInterface
public interface StrategiPenilaian {

    double hitungSkor(StatistikPemain statistik);
}
