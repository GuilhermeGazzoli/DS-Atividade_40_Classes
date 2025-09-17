package Questao05;

public class MainProduto {
	public static void main(String[] args) {
        Produto remedio = new Produto();

        remedio.nome = "Pilula Milagre";
        remedio.preco = 500.0;
        remedio.estoque = 10;

        remedio.mostrarDados();
    }
}
