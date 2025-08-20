package Atividades;

public class ObjetoComputador {
	public static void main(String[] args) {
		Computador computador1 = new Computador();
		Computador computador2 = new Computador();
		
		computador1.setCor("Preto");
		computador1.setMarca("Sansung");
		computador1.setProcessamento("");
		computador1.setValor("5.198,00");
		
		computador2.setCor("Branco");
		computador2.setMarca("Dell");
		computador2.setProcessamento("");
		computador2.setValor("2.898,00");
		
		System.out.println(computador1.getCor());
		System.out.println(computador1.getMarca());
		System.out.println(computador1.getProcessamento());
		System.out.println(computador1.getValor());
		
		System.out.println("  ");
		
		System.out.println(computador2.getCor());
		System.out.println(computador2.getMarca());
		System.out.println(computador2.getProcessamento());
		System.out.println(computador2.getValor());
		
		
	}
	
}