package metodo_construtor;

public class Consulta {
	private String data;
	private String nomePaciente;
	private String nomeDentista;

	public Consulta() {

	}

	public Consulta(String data, String nomePaciente, String nomeDentista) {
		this.data = data;
		this.nomePaciente = nomePaciente;
		this.nomeDentista = nomeDentista;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getData() {
		return data;
	}

	public void setnomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}

	public String getNomeDentista() {
		return nomeDentista;
	}

}
