package model;

public class Kandidat extends Peserta {
    private static final double BATAS_MINIMUM = 85.0;

    public Kandidat() {
        super();
    }

    public Kandidat(int id, String name, String path, double writing, double coding, double interview) {
        super(id, name, path, writing, coding, interview);
    }

    public Kandidat(String name, String path, double writing, double coding, double interview) {
        super(0, name, path, writing, coding, interview);
    }

    @Override
    public double hitungScore() {
        return (writing + coding + interview) / 3.0;
    }

    @Override
    public String getStatus() {
        return hitungScore() >= BATAS_MINIMUM ? "DITERIMA" : "TIDAK DITERIMA";
    }

    public static double getBatasMinimum() {
        return BATAS_MINIMUM;
    }
}
