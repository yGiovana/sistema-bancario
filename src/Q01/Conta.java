package Q01;

    public class Conta {
        private Integer numero;
        private Cliente titular;
        private Double saldo;

        public Conta(Integer n, Cliente t) {
            this.numero = n;
            this.titular = t;
            this.saldo = 0.0;
        }

        public Conta() {
        }

        public Double getSaldo() {
            return this.saldo;
        }

        public void setTitular(Cliente novoTitular) {
            this.titular = novoTitular;
        }

        public Cliente getTitular() {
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
                System.out.println("Valor invalido!");
            } else {
                this.saldo += valor;
            }
        }

        public void sacarVersao2(Double valorSaque) {
            if (valorSaque <= 0) {
                throw new RuntimeException("Valor de saque invalido");
            } else if (valorSaque > this.saldo) {
                throw new RuntimeException("Valor de saque excedido");
            } else {
                this.saldo -= valorSaque;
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

        public void fazerPix(Conta contadestino, Double valor) {
            if (this.sacar(valor)) {
                contadestino.depositar(valor);
            }
        }
    }

