public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("123456", "Daniel", 1300.0);
        ContaBancaria conta2 = new ContaBancaria("789012", "Bruno", 800.0);
        
        conta1.consultarSaldo();
        conta1.depositar(300.0);
        conta1.consultarSaldo();
        conta1.sacar(200.0);
        conta1.consultarSaldo();
        conta1.sacar(1500.0); 
        
        
        conta2.consultarSaldo();
        conta2.depositar(1000.0);
        conta2.consultarSaldo();
        conta2.sacar(700.0);
        conta2.consultarSaldo();
        conta2.depositar(-100.0); 
    }
}