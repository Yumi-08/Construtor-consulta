package metodo_construtor;

public class ConstrutorPessoa {

	public static void main(String[] args) {
		Pessoa pessoa1 = new Pessoa();
		pessoa1.setNome("Ronaldo");
		pessoa1.setIdade(47);
		System.out.println(pessoa1.getNome() + "sua idade é " + pessoa1.getIdade());

		System.out.println("#######################");
		Pessoa pessoa2 = new Pessoa("Justin", 30);
		System.out.println(pessoa2.getNome() + "sua idade é " + pessoa2.getIdade());

		System.out.println("#######################");
		Pessoa pessoa3 = new Pessoa("Luan");
		System.out.println(pessoa3.getNome());

		System.out.println("#######################");
		Pessoa pessoa4 = new Pessoa(99);
		System.out.println("a idade de João é " + pessoa4.getIdade());
	}

}
