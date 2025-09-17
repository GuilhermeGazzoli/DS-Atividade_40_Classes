package Questao08;

public class MainContaBancaria {
	public static void main(String[] args) {
        ContaBancaria cliente = new ContaBancaria();

        cliente.titular = "Luis inacio lula da silva";
        cliente.saldo = 1.0;
        cliente.numeroConta = "171";

        cliente.mostrarDados();
    }
}
