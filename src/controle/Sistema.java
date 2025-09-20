/* ***************************************************************
 * Classe Sistema
 * Funcao: possui todas as funcionalidades que o sistema pode fazer:
 * 		1. adicionar um novo paciente a sua respectiva fila
 * 		2. chamar o proximo paciente de acordo com a prioridade
 * 		3. exibir o estado atual de cada fila
 * 		4. gerar o relatorio final dos pacientes atendidos
 * *************************************************************** */
package controle;
import modelo.FilaEncadeada;
import modelo.Paciente;

public class Sistema {
	private FilaEncadeada<Paciente> filaVerde;
	private FilaEncadeada<Paciente> filaAmarela;
	private FilaEncadeada<Paciente> filaVermelha;
	private FilaEncadeada<Paciente> pacientesJaAtendidos;
	private int contador;
	private int[] pacientesAtendidos = {0,0,0};
	
	/* ***************************************************************
	 * Construtor
	 */
	public Sistema() {
		filaVerde = new FilaEncadeada<>();
		filaAmarela = new FilaEncadeada<>();
		filaVermelha = new FilaEncadeada<>();
		pacientesJaAtendidos = new FilaEncadeada<>();
		contador=0;
	}	//fim do construtor ******************************************
	
	/*****************************************************************************
	* Método: getProximo
	* Descrição: verifica se ha alguem de prioridade vermelha, se tiver chama o 
	* primeiro da fila vermelha. Caso nao haja, verifica se existem pessoas na fila 
	* verde e amarela e a cada 4 amarelas atende uma verde
	*/
	public Paciente getProximo() throws Exception {
		Paciente temp;
		if(filaVermelha.estaVazia()) {
			if(filaAmarela.estaVazia() && filaVerde.estaVazia()) {	//nao tem ngm em nenhuma fila
				return null;
			}	//fim do if
			else if(!filaAmarela.estaVazia() ) {	//tem gente na fila amarela
				
				if(!filaVerde.estaVazia()) {	//tem gente na fila verde
					if(contador==4) {
						contador =0;
						pacientesAtendidos[0]++;
						System.out.println("Chamou verde");
						temp = filaVerde.desinfileirar();
						
					}else {
						contador++;
						pacientesAtendidos[1]++;
						System.out.println("Chamou amarelo");
						temp = filaAmarela.desinfileirar();
					}//fim do if-else
					
				}else {//nao tem ngm na fila verde, mas tem na amarela
					contador++;
					pacientesAtendidos[1]++;
					System.out.println("Chamou amarelo");
					temp = filaAmarela.desinfileirar();
				}
				
			}
			else {	//nao tem ninguem na fila amarela entao podem chamar so os da verde
				contador =0;
				pacientesAtendidos[0]++;
				System.out.println("Chamou verde");
				temp = filaVerde.desinfileirar();
			}
			
		}//fim do if da fila vermelha
		else {//tem gente na fila vermelha
			pacientesAtendidos[2]++;
			System.out.println("Chamou vermelho");
			temp = filaVermelha.desinfileirar();
			
		}//fim do else da fila vermelha
		
		pacientesJaAtendidos.enfileirar(temp);
		return temp;
		
	}	//fim do metodo getProximo ***********************************************
	
	/*****************************************************************************
	* Método: adicionarPaciente
	* Descrição: cria um novo paciente e adiciona ele a sua respectiva fila de 
	* acordo com seu estado
	*/
	public void adicionarPaciente(String nome, String estado) throws Exception {
		Paciente novo = new Paciente(nome, estado);
		if(estado.equals("verde")) {
			filaVerde.enfileirar(novo);
			System.out.println(tamanhoDaFilaVerde());
		}else if(estado.equals("amarelo")) {
			filaAmarela.enfileirar(novo);
			System.out.println(tamanhoDaFilaAmarela());
		}else if(estado.equals("vermelho")) {
			filaVermelha.enfileirar(novo);
			System.out.println(tamanhoDaFilaVermelha());
		}else {
			throw new Exception ("Erro ao cadastrar paciente!");
		}
		
	}	//fim do adicionarPaciente ************************************************
	
	/*****************************************************************************
	* Método: tamanhos
	* Descrição: retorna o tamanho de cada fila
	*/
	public int tamanhoDaFilaVermelha() {
		return filaVermelha.tamanho();
	}
	public int tamanhoDaFilaAmarela() {
		return filaAmarela.tamanho();
	}
	public int tamanhoDaFilaVerde() {
		return filaVerde.tamanho();
	}	//*************************************************************************
	
	/*****************************************************************************
	* Método: getRelarotio
	* Descrição: retorna quantos pacientes foram atendidos de cada fila
	*/
	public String getRelatorioVermelho() {
		return pacientesAtendidos[2] +" pacientes em estado grave";
	}
	public String getRelatorioAmarelo() {
		return pacientesAtendidos[1] +" pacientes em estado moderado";
	}
	public String getRelatorioVerde() {
		return pacientesAtendidos[0] +" pacientes em estado leve";
	}	//**************************************************************************
	
	/*****************************************************************************
	* Método: getPacientesAtendidos
	* Descrição: desenfileira toda a lista pacientesJaAtendidos e imprime os dados
	* de cada um deles
	*/
	public FilaEncadeada<Paciente> getPacientesAtendidos() {
		return pacientesJaAtendidos;
	}
}
