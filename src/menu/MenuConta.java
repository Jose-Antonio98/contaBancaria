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
            System.out.println("4. Voltar ao menu principal");
            int option = util.requestOption("Digite o número da opção desejada: ", 4);

            switch (option) {
                case 1:
                    System.out.println(account.accountInformation());
                    util.clearConsole();
                    break;
                case 2:
                    
                    break;
                case 3:
                   
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
        }
    }
}