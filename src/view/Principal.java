package view;

import java.util.Scanner;

import controller.PlayerController;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PlayerController pc = new PlayerController();

		int opc = 0;

		while (opc != 9) {

			System.out.println("\n===== VITUFY =====" 
					+ "\n1 - Adicionar música" 
					+ "\n2 - Remover música"
					+ "\n3 - Executar playlist" 
					+ "\n9 - Sair");

			opc = sc.nextInt();
			sc.nextLine();

			switch (opc) {

			case 1:
				pc.montaMusica();
				break;
				
			case 2:
				pc.remocao();
				break;
			
			case 3:
				pc.rodaPlaylist();
				break;
				
			case 9:
				System.out.println("Encerrando Vitufy...");
				break;
				
			default:
				System.out.println("Opção inválida");
			}
		}
		sc.close();
	}
}
