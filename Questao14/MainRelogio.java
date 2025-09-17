package Questao14;

public class MainRelogio {
	public static void main(String[] args) {
        Relogio mostrador_horas = new Relogio();

        mostrador_horas.marca = "Bolex";
        mostrador_horas.tipo = "Analogico";
        mostrador_horas.preco = 1420000.0;

        mostrador_horas.mostrarDados();
    }
}
