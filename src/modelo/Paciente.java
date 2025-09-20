package modelo;
/* ***************************************************************
 * Classe Paciente
 * Funcao: objeto que guarda o nome e o estado de cada paciente que
 * chega no pronto-socorro
 * *************************************************************** */
public class Paciente {
	
	private static int cont;
	private int senha;
	private String nome;
	private String estado;	//verde, amarelo ou vermelho
	
	/* ***************************************************************
	 * Construtor
	 */
	public Paciente(String nome, String estado) {
		this.nome = nome;
		this.estado = estado;
		cont++;
		senha = cont;
	}	//fim do construtor *****************************************

	
	/* ***************************************************************
	 * Getters e Setters
	 */
	public int getSenha() {
		return senha;
	}	//fim getSenha

	public String getNome() {
		return nome;
	}	//fim getNome

	public void setNome(String nome) {
		this.nome = nome;
	}	//fim setNome

	public String getEstado() {
		return estado;
	}	//fim getEstado

	public void setEstado(String estado) {
		this.estado = estado;
	}	//fim setEstado
	// *****************************************************************
	
}	//fim da classe paciente
