package Q03;

import Q01.Conta;
import java.util.ArrayList;
import java.util.List;

    public class Cliente extends Q01.Cliente {
        private String nome;
        private String dataNascimento;
        private String email;
        private List<Conta> contas;

        public Cliente(String n, String dt, String e) {
            this.nome = n;
            this.dataNascimento = dt;
            this.email = e;
            this.contas = new ArrayList<>();
        }

        public void adicionarConta(Conta conta) {
            this.contas.add(conta);
        }

        public List<Conta> getContas() {
            return contas;
        }

        public String getNome() {
            return this.nome;
        }

        public void setNome(String novoNome) {
            this.nome = novoNome;
        }

        public String getDataMascimento() {
            return this.dataNascimento;
        }

        public void setDataMascimento(String novaDataMascimento) {
            this.dataNascimento = novaDataMascimento;
        }

        public String getEmail() {
            return this.email;
        }
    }
