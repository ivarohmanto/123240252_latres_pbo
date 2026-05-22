package database;

import java.util.List;
import model.Kandidat;

public interface CRUDInterface {
    boolean tambah(Kandidat kandidat);
    List<Kandidat> getAll();
    boolean update(Kandidat kandidat);
    boolean delete(int id);
}
