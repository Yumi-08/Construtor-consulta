package metodo_construtor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		Consulta Consulta1 = new Consulta();
		Consulta1.setData("08/01/2009");
		Consulta1.setNomePaciente("Yumi");
		Consulta1.setNomeDentista("Viviane");
		System.out.println(Consulta1.getNomePaciente() + " o dia da consulta é:  " + Consulta1.getData()
				+ " seu dentista é:  " + Consulta1.getNomeDentista());
	}
}
