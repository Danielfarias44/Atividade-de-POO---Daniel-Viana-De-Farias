public class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;
    
    public ContaBancaria(String numeroConta, String titular, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("depósito de R$" + valor + " realizado com sucesso");
        } else {
            System.out.println("valor de depósito inválido");
        }
    }
    public void sacar(double valor) {
        if (valor > 0) {
            if (saldo >= valor) {
                saldo -= valor;
                System.out.println("saque de R$" + valor + " realizado com sucesso");
            } else {
                System.out.println("daldo insuficiente para saque");
            }
        } else {
            System.out.println("valor de saque inválido");
        }
    }

    public void consultarSaldo() {
        System.out.println("saldo atual: R$" + saldo);
    }
    
    public String getNumeroConta() {
        return numeroConta;
    }
    
    public String getTitular() {
        return titular;
    }
    
    public double getSaldo() {
        return saldo;
    }
}