public class Conta{
    public static void main(String[] args){

        Banco moeda = new Banco(2000);

        moeda.sacar(500);
        moeda.depositar(1000);

        System.out.println("Saldo: " + moeda.getSaldo());

    }
}