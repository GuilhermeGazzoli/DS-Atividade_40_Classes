package Questao24;

public class MainPassagemViagem {
	public static void main(String[] args) {
        PassagemViagem ticket = new PassagemViagem();

        ticket.destino = "Coreia do Norte";
        ticket.data = "25/12/2025";
        ticket.preco = 50.0;

        ticket.mostrarDados();
    }
}
