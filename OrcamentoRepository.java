import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class OrcamentoRepository {

    private static Database database;
    private static Dao<Orcamento, Integer> dao;

    private List<Orcamento> loadedOrcamentos;
    private Orcamento loadedOrcamento;

    public OrcamentoRepository(Database database) {
        setDatabase(database);
        loadedOrcamentos = new ArrayList<>();
    }

    public static void setDatabase(Database db) {
        database = db;

        try {
            dao = DaoManager.createDao(database.getConnection(), Orcamento.class);
            TableUtils.createTableIfNotExists(database.getConnection(), Orcamento.class);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // CREATE
    public Orcamento create(Orcamento o) {
        try {
            dao.create(o);
            loadedOrcamento = o;
            loadedOrcamentos.add(o);
        } catch (SQLException e) {
            System.out.println(e);
        }
        return o;
    }

    // READ BY ID
    public Orcamento loadFromId(int id) {
        try {
            loadedOrcamento = dao.queryForId(id);
        } catch (SQLException e) {
            System.out.println(e);
        }
        return loadedOrcamento;
    }

    // READ ALL
    public List<Orcamento> loadAll() {
        try {
            loadedOrcamentos = dao.queryForAll();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return loadedOrcamentos;
    }

    // UPDATE
    public void update(Orcamento o) {
        try {
            dao.update(o);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void delete(Orcamento o) {
        try {
            dao.delete(o);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}