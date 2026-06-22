package Q03;

import java.util.Scanner;

public class TestaContaMultiplas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Cadastro de Cliente:");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();

        System.out.print("Data de Nascimento: ");
        String data = leitor.nextLine();

        System.out.print("Email: ");
        String email = leitor.nextLine();

        Cliente cliente = new Cliente(nome, data, email);

        System.out.print("Número da primeira conta: ");
        Integer numero1 = leitor.nextInt();
        Conta conta1 = new Conta(numero1, cliente);
        cliente.adicionarConta(conta1);

        System.out.print("Número da segunda conta: ");
        Integer numero2 = leitor.nextInt();
        Conta conta2 = new Conta(numero2, cliente);
        cliente.adicionarConta(conta2);

        System.out.print("Depósito na Conta " + numero1 + ": ");
        conta1.depositar(leitor.nextDouble());

        System.out.print("Transferência da Conta " + numero1 + " para Conta " + numero2 + ": ");
        Double valorTransferencia = leitor.nextDouble();
        conta1.fazerPix(conta2, valorTransferencia);
        System.out.println();


        System.out.println("Relatório do cliente:");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Total de contas: " + cliente.getContas().size());

        for (Q01.Conta conta : cliente.getContas()) {
            System.out.println("Conta: " + conta.getNumero());
            System.out.println("Saldo: R$ " + conta.getSaldo());
        }

    }
}