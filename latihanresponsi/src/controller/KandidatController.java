package controller;

import database.KandidatDAO;
import model.Kandidat;
import java.util.List;

public class KandidatController {
    private final KandidatDAO dao;

    public KandidatController() {
        this.dao = new KandidatDAO();
    }

    public boolean tambahKandidat(String name, String path,
                                   double writing, double coding, double interview) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kandidat tidak boleh kosong.");
        }
        if (!path.equals("Android Dev") && !path.equals("Web Dev")) {
            throw new IllegalArgumentException("Path harus Android Dev atau Web Dev.");
        }
        validasiNilai(writing, coding, interview);

        Kandidat k = new Kandidat(name.trim(), path, writing, coding, interview);
        return dao.tambah(k);
    }

    public List<Kandidat> getAllKandidat() {
        return dao.getAll();
    }

    public boolean updateKandidat(int id, String name, String path,
                                   double writing, double coding, double interview) {
        if (id <= 0) {
            throw new IllegalArgumentException("Pilih kandidat yang akan diupdate.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kandidat tidak boleh kosong.");
        }
        validasiNilai(writing, coding, interview);

        Kandidat k = new Kandidat(id, name.trim(), path, writing, coding, interview);
        return dao.update(k);
    }

    public boolean deleteKandidat(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Pilih kandidat yang akan dihapus.");
        }
        return dao.delete(id);
    }

    private void validasiNilai(double writing, double coding, double interview) {
        if (writing < 0 || writing > 100) {
            throw new IllegalArgumentException("Nilai Writing harus antara 0 - 100.");
        }
        if (coding < 0 || coding > 100) {
            throw new IllegalArgumentException("Nilai Coding harus antara 0 - 100.");
        }
        if (interview < 0 || interview > 100) {
            throw new IllegalArgumentException("Nilai Interview harus antara 0 - 100.");
        }
    }
}
