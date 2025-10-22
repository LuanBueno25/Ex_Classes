package Relacoes_entreClasses;

public class Main_Empresa_Departamento {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("Classe A");
		Empresa empresa = new Empresa("SENAI", departamento);
		
		System.out.println("A empresa é " + empresa.getNome() + "\nNo departamento: " + departamento.getNome());

	}

}
