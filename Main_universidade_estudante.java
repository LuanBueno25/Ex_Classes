package Relacoes_entreClasses;

public class Main_universidade_estudante {

	public static void main(String[] args) {

		Universidade universidade = new Universidade("USP");

		Estudante estudante = new Estudante("João", universidade);

		System.out.println("Estudante: " + estudante.getNome() + "\nUniversidade: " + universidade.getNome());
	}

}
