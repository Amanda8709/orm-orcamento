public class Main {

    public static void main(String[] args) {

        Database db = new Database("banco.db");
        OrcamentoRepository repo = new OrcamentoRepository(db);

        Orcamento o = new Orcamento();
        o.setDescricao("Notebook gamer");
        o.setValor(4500);

        repo.create(o);

        System.out.println(repo.loadAll());
    }
}
