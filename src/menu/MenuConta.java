package menu;

import model.Conta;
import menu.util.Util;

public class MenuConta {


    private Conta account;

    public void start(Conta account) {
        this.account = account;
        Util util = new Util();

        while (true) {
            System.out.println("1. Ver informações da conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Ver saldo");
            System.out.println("5. Ver informações do limite especial");
            System.out.println("6. Voltar ao menu principal");
            int option = util.requestOption("Digite o número da opção desejada: ", 6);

            switch (option) {
                case 1:
                    System.out.println(account.accountInformation());
                    util.clearConsole();
                    break;
                case 2:
                    double depositAmount = util.readDouble("Digite o valor a ser depositado: ");
                    try {
                        account.deposit(depositAmount);
                        System.out.println("Depósito realizado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    double withdrawalAmount = util.readDouble("Digite o valor a ser sacado: ");
                    try {
                        account.withdraw(withdrawalAmount);
                        System.out.println("Saque realizado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4: System.out.println("Saldo da conta: " + account.getBalance());
                        System.out.println("Limite especial disponível: " + account.getSpecialLimit());
                    break;
                case 5:
                    System.out.println("Limite especial disponível: " + account.getSpecialLimit());
                    System.out.println("Limite especial utilizado: " + account.getUsedSpecialLimit());
                    System.out.println("Saldo total: " + (account.getBalance() + account.getSpecialLimit() - account.getUsedSpecialLimit()));
                    break;
                case 6:
                    double billAmount = util.readDouble("Digite o valor da conta a pagar: ");
                    try {
                        account.paybill(billAmount);
                        System.out.println("Conta paga com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Voltando ao menu principal...");
                    return;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
        }
    }
}