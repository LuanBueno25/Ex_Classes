package Relacoes_entreClasses;

public class Main_Livro_Autor {

	public static void main(String[] args) {
		Livro livro = new Livro("IT: A coisa", "Marco");

		System.out.println("O livro " + livro.getTitulo() + " Foi feito pelo " + livro.getAutor());
	}

}
