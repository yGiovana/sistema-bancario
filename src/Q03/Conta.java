package Q03;



    public class Conta extends Q01.Conta {
        private Integer numero;
        private Cliente titular;
        private Double saldo;

        public Conta(Integer n, Cliente t) {
            this.numero = n;
            this.titular = t;
            this.saldo = 0.0;

            this.titular.adicionarConta(this);
        }

        public Double getSaldo() {
            return this.saldo;
        }

        public void setTitular(Cliente novoTitular) {
            this.titular = novoTitular;
        }

        public Q01.Cliente getTitular() {
            return this.titular;
        }

        public void setNumero(Integer novoNumero) {
            this.numero = novoNumero;
        }

        public Integer getNumero() {
            return this.numero;
        }

        public void depositar(double valor) {
            if (valor <= 0) {
                System.out.println("Valor invalid!");
            } else {
                this.saldo += valor;
            }
        }

        public Boolean sacar(Double valor) {
            if (valor <= 0) {
                System.out.println("Impossivel, valor incorrect!");
                return false;
            } else if (valor > this.saldo) {
                System.out.println("Impossivel, valor insufficiente!");
                return false;
            } else {
                this.saldo -= valor;
                System.out.println("Saque realizado com sucesso!");
                return true;
            }
        }

        public void fazerPix(Conta contabestino, Double valor) {
            if (this.sacar(valor)) {
                contabestino.depositar(valor);
            }
        }
    }

