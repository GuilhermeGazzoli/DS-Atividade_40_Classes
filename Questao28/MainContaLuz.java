package Questao28;

public class MainContaLuz {
	public static void main(String[] args) {
        ContaLuz conta = new ContaLuz();

        conta.mes = "12";
        conta.valor = 700.0;
        conta.dataVencimento = "25/12/2001";

        conta.mostrarDados();
    }
}
