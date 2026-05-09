package controller;

import java.util.Scanner;

import br.elinos.ListaGenerica.Lista;
import model.Musica;

public class PlayerController {
	Lista<Musica> playlist = new Lista<>();

	public void adicionaMusica(Lista<Musica> lista, String musica) throws Exception {
		String[] dados = musica.split(";");
		
		String nome = dados[0];
		String artista = dados[1];
		int duracao = Integer.parseInt(dados[2]);
		
		Musica m = new Musica(nome, artista, duracao);
		
		if (lista.isEmpty()) {
			lista.addFirst(m);
		} else {
			lista.addLast(m);
		}
		System.out.println("Música adicionada!");
	}
	
	public void removeMusica(Lista<Musica> lista, int posicao) throws Exception {
		if (lista.isEmpty()) {
			throw new Exception("Playlist vazia");
		}
		lista.remove(posicao);
		System.out.println("Música removida");
	}
	
	public void executaPlaylist(Lista<Musica> lista) throws Exception {
		if (lista.isEmpty()) {
			throw new Exception("Playlist vazia");
		}
		
		for (int i = 0; i < lista.size(); i ++) {
			Musica musica = lista.get(i);
			System.out.println(musica);
			// Bonus
			Thread.sleep(musica.getDuracao() * 1000);
		}
	}

	public void montaMusica() {
		Scanner sc = new Scanner(System.in);
		
		String nome;
        String artista;
        int duracao;

        System.out.print("Nome da música: ");
        nome = sc.nextLine();

        System.out.print("Nome do artista: ");
        artista = sc.nextLine();

        System.out.print("Duração (segundos): ");
        duracao = sc.nextInt();
        sc.nextLine();
        
        String musica = nome + ";" + artista + ";" + duracao;

        try {
			adicionaMusica(playlist, musica);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void remocao() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Posição para remover: ");
        int posicao = sc.nextInt();
        sc.nextLine();

        try {
			removeMusica(playlist, posicao);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void rodaPlaylist() {
		System.out.println("\n>> Executando Playlist...\n");
		try {
			executaPlaylist(playlist);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
