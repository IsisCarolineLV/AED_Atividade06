package modelo;

public interface IFila<TipoG> {
	
	public void fazVazia();
	
	public boolean estaVazia();
	
	public TipoG getPrimeiro();
	
	public void enfileirar(TipoG objeto) throws Exception;
	
	public TipoG desinfileirar() throws Exception;
	
}	//fim da interface IFila
