package model;

public class Conta implements Titular {

    private String name;
    private String cpf;
    private double balance;
    private double specialLimit;
    private double usedSpecialLimit;

    private static final double MIN_SPECIAL_LIMIT = 50.0;
    private static final double SPECIAL_LIMIT_RATE = 0.5;
    private static final double DEFAULT_BALANCE = 0.0;
    private static final double INTEREST_RATE_SPECIAL_LIMIT = 0.2;

    public Conta(String name, String cpf, double balance) {

        validateName(name);
        validateCpf(cpf);

        this.name = name;
        this.cpf = normalizeCpf(cpf);
        this.balance = balance != 0 ? balance : DEFAULT_BALANCE;

        setSpecialLimit();
    }

    @Override
    public String getNome() {
        return name;
    }

    @Override
    public void setNome(String name) {
        validateName(name);
        this.name = name;
    }

    @Override
    public String getCpf() {
        return cpf;
    }

    @Override
    public void setCpf(String cpf) {
        validateCpf(cpf);
        this.cpf = normalizeCpf(cpf);
    }

    public double getBalance() {
        return balance;
    }

    private void setBalance(double balance) {
        this.balance = balance;
    }

    public double getSpecialLimit() {
        return specialLimit;
    }

    public double getAvailableSpecialLimit() {
        return specialLimit;
    }

    public double getUsedSpecialLimit() {
        return usedSpecialLimit;
    }

    public double getAvailableBalance() {
        return balance + specialLimit;
    }

    public double getSpecialLimitDebt() {
        return usedSpecialLimit +
                (usedSpecialLimit * INTEREST_RATE_SPECIAL_LIMIT);
    }

    private void setSpecialLimit() {

        if (balance <= 500) {
            this.specialLimit = MIN_SPECIAL_LIMIT;
        } else {
            this.specialLimit = balance * SPECIAL_LIMIT_RATE;
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "O valor do saque deve ser positivo.");
        }

        if (amount > getAvailableBalance()) {
            throw new IllegalArgumentException(
                    "Saldo insuficiente.");
        }

        if (amount <= balance) {

            setBalance(balance - amount);

        } else {

            double remainingAmount = amount - balance;

            setBalance(0);

            specialLimit -= remainingAmount;

            usedSpecialLimit += remainingAmount;
        }
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "O valor do depósito deve ser positivo.");
        }

        setBalance(balance + amount);

        paySpecialLimit();
    }

    private void paySpecialLimit() {

        if (usedSpecialLimit <= 0 || balance <= 0) {
            return;
        }

        double totalDebt = getSpecialLimitDebt();

        // Quitação total
        if (balance >= totalDebt) {

            setBalance(balance - totalDebt);

            specialLimit += usedSpecialLimit;

            usedSpecialLimit = 0;

            return;
        }

        // Quitação parcial
        double payment = balance;

        setBalance(0);

        double principalRatio = usedSpecialLimit / totalDebt;

        double principalPaid = payment * principalRatio;

        usedSpecialLimit -= principalPaid;

        specialLimit += principalPaid;
    }

    public boolean isUsingSpecialLimit() {
        return usedSpecialLimit > 0;
    }

    public void paybill(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "O valor da conta a pagar deve ser positivo.");
        }

        withdraw(amount);
    }

    public String accountInformation() {

        return String.format(
                """
                        Titular: %s
                        CPF: %s
                        Saldo: R$ %.2f
                        Limite Disponível: R$ %.2f
                        Limite Utilizado: R$ %.2f
                        Dívida do Cheque Especial: R$ %.2f
                        Utilizando Cheque Especial: %s
                        """,
                name,
                cpf,
                balance,
                getAvailableSpecialLimit(),
                usedSpecialLimit,
                getSpecialLimitDebt(),
                isUsingSpecialLimit() ? "Sim" : "Não");
    }

    private void validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do titular não pode ser vazio.");
        }
    }

    private void validateCpf(String cpf) {

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException(
                    "CPF inválido.");
        }

        cpf = normalizeCpf(cpf);

        if (cpf.length() != 11) {
            throw new IllegalArgumentException(
                    "CPF deve ter 11 números.");
        }
    }

    private String normalizeCpf(String cpf) {
        return cpf.replaceAll("\\D", "");
    }
}