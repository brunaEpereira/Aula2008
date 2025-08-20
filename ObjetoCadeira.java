package Atividades;

public class ObjetoCadeira {
	public static void main(String[] args) {
		Cadeira cadeira1 = new Cadeira();
		Cadeira cadeira2 = new Cadeira();
		
		cadeira1.setCor("Preta");
		cadeira1.setMaterial(" alumínio");
		cadeira1.setModelo("escritório");
		cadeira1.setTamanho("M");
		
		cadeira2.setCor("Cinza");
		cadeira2.setMaterial("aço carbono");
		cadeira2.setModelo("de balanço");
		cadeira2.setTamanho("G");
		

		System.out.println(cadeira1.getCor());
		System.out.println(cadeira1.getMaterial());
		System.out.println(cadeira1.getModelo());
		System.out.println(cadeira1.getTamanho());
		
		System.out.println("  ");
		
		System.out.println(cadeira2.getCor());
		System.out.println(cadeira2.getMaterial());
		System.out.println(cadeira2.getModelo());
		System.out.println(cadeira2.getTamanho());
		
	}

}
