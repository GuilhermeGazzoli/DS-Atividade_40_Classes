package Questao26;

public class MainTeclado {
	public static void main(String[] args) {
        Teclado teclador = new Teclado();

        teclador.marca = "Pazer";
        teclador.tipo = "Membrana";
        teclador.preco = 1788.0;

        teclador.mostrarDados();
    }
}
