package Q01;

public class Cliente {
    private String nome;
    private String dataMascimento;
    private String email;

    public Cliente(String n, String dt, String e) {
        this.nome = n;
        this.dataMascimento = dt;
        this.email = e;
    }

    public Cliente() {
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public String getDataMascimento() {
        return this.dataMascimento;
    }

    public void getDataMascimento(String novaDataMascimento) {
        this.dataMascimento = novaDataMascimento;
    }

    public String getEmail() {
        return this.email;
    }
}