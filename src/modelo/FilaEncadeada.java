package modelo;

public class FilaEncadeada<TipoG> implements IFila<TipoG>{
	ListaGenerica<TipoG> lista = new ListaGenerica<>();
	
	/*****************************************************************************
	* Método: fazVazia
	* Descrição: chama o metodo limpar da listaGenerica
	*/
	public void fazVazia() {
		lista.limpar();
	}	//fim do fazVazia ********************************************************
	
	/*****************************************************************************
	* Método: estaVazia
	* Descrição: verifica se a lista possui algum elemento, se sim entao retorna 
	* falso.
	*/
	public boolean estaVazia() {
		if(lista.tamanho()>0) {
			return false;
		}	//fim do if
		return true;
	}	//fim do estaVazia	******************************************************
	
	/*****************************************************************************
	* Método: getPrimeiro
	* Descrição: chama o metodo getPrimeiro da ListaGenerica
	*/
	public TipoG getPrimeiro() {
		return lista.getPrimeiro();	
	}	//fim do getPrimeiro *****************************************************
	
	/*****************************************************************************
	* Método: enfileirar
	* Descrição: insere o objeto de TipoG passado por parametro no fim da lista
	*/
	public void enfileirar(TipoG objeto) throws Exception{
		lista.inserirFim(objeto);
	}	//fim do enfileirar ******************************************************
	
	/*****************************************************************************
	* Método: desinfileirar
	* Descrição: remove o primeiro elemento da lista
	*/
	public TipoG desinfileirar() throws Exception{
		TipoG elemento = lista.getPrimeiro();
		lista.remover(elemento);
		return elemento;
	}	//fim do desinfileirar **************************************************
	
	/*****************************************************************************
	* Método: desinfileirar
	* Descrição: chama o metodo tamanho da ListaGenerica
	*/
	public int tamanho() {
		return lista.tamanho();
	}	//fim do tamanho *********************************************************
	
} // fim da Classe FilaEncadeada
