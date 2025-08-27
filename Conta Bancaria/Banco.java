public class Banco{
    private double Saldo;

    public Banco(double SaldoInicial){
        this.Saldo = SaldoInicial;
    }

    public double getSaldo(){
        return Saldo;
    }
    
    public void depositar(double Valor){
        if (Valor > 0){
            Saldo += Valor;
        } else{
            System.out.println("Deposito invalido!");
        }
    }

    public void sacar(double Valor){
        if (Valor > 0 && Valor <= Saldo){
            Saldo -= Valor;
        } else {
            System.out.println("Saque invalido!");
        }
    }

}