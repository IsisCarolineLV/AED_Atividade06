package modelo;

public class ListaGenerica<TipoG>{
	private ElementoGenerico<TipoG> head;  //aponta para o primeiro
    private ElementoGenerico<TipoG> tail;  //aponta para o ultimo

    public ListaGenerica() { //construtor
        head = new ElementoGenerico<> (null, null);
        tail = new ElementoGenerico<> (null, null);
    }   //fim do construtor

    //Getters e Setters
    public ElementoGenerico<TipoG> getHead(){
        return head;
    }
    public ElementoGenerico<TipoG> getTail(){
        return tail;
    }
    public void setHead(ElementoGenerico<TipoG> head){
        this.head=head;
    }
    public void setTail(ElementoGenerico<TipoG> tail){
        this.tail=tail;
    }

    public void inserirInicio(TipoG item){
        if(head.getNext()!=null){                       //se a lista NAO esta vazia
            head.getNext().inserirAntes(item, this);     
        }
        else{                                           //se a lista ESTA vazia
        	ElementoGenerico<TipoG> novoElemento = new ElementoGenerico<TipoG>(item,head.getNext());
            head.setNext(novoElemento); //o head e o tail
            tail.setNext(novoElemento); //apontam pra ele
        }  
    }   //fim do inserirInicio

    public void inserirFim(TipoG item){
        if(tail.getNext()!=null){                       //se a lista NAO esta vazia
            tail.getNext().inserirDepois(item, this);
        }
        else{                                           //se a lista ESTA vazia
        	ElementoGenerico<TipoG> novoElemento = new ElementoGenerico<TipoG>(item,tail.getNext());
            tail.setNext(novoElemento); //o head e o tail
            head.setNext(novoElemento); //apontam pra ele
        } 
    }   //fim do inserirFim

    public String exibirLista(){
        String impressao="Lista:   ";
        if(head.getNext()==null){
            return "lista vazia";
        }
        ElementoGenerico<TipoG> temp = head;   //temp vai receber cada elemento da lista comecando pelo head
        while(temp.getNext()!=tail.getNext().getNext()){
            temp=temp.getNext();    //recebe o proximo elemento
            if(temp.getData()!=null)
                impressao+=temp.getData()+"   ";          
        }
        return impressao;
    }   //fim do exibirLista

    public void remover(TipoG item) throws Exception{
    	ElementoGenerico<TipoG> ptr = head;  //elemento atual
    	ElementoGenerico<TipoG> prevPtr = null;        //elemento anterior ao atual
        while(!item.equals(ptr.getData())){
            prevPtr = ptr;          //recebe o elemento atual
            ptr = ptr.getNext();    //recebe o proximo elemento
            if(ptr==null){  //caso tenha chegado ao tail
                throw new Exception ("elemento nao existe na lista");
            }
        }
        if(tail.getNext()==ptr){    //se removeu o ultimo elemento
            tail.setNext(prevPtr);  //o tail passa a apontar pro anterior
        }
        prevPtr.setNext(ptr.getNext()); //pula o ptr
        ptr.setNext(null);  //ptr deixa de apontar e ser apontado = eh apagado da memoria
    }   //fim do remover

    public TipoG getPrimeiro(){
        if(head.getNext()==null){
            return null;
        }
        return head.getNext().getData();
    }

    public TipoG getUltimo(){
        return tail.getNext().getData();
    }

    //==================================  METODOS EXTRAS  ==================================//
    public ElementoGenerico<TipoG> get(int posicao){   //retorna o elemento da posicao x
        int cont=0;
        ElementoGenerico<TipoG> temp = head.getNext();
        while(cont!=posicao){
            temp = temp.getNext();
            if(temp==null){
                return null;
            }
            cont++;
        }
        return temp;
    }

    public int tamanho(){
        int cont=0;
        ElementoGenerico<TipoG> temp=head;
        while(temp.getNext()!=null){    //temp for o ultimo elemento
            temp=temp.getNext();    //recebe o proximo elemento
            cont++;
        }
        return cont;
    }   //fim de tamnho

    public boolean buscar(TipoG item){
    	ElementoGenerico<TipoG> ptr = head;  //elemento atual

        while(!item.equals(ptr.getData())){
            ptr = ptr.getNext();    //recebe o proximo elemento
            if(ptr==null){  //caso tenha chegado ao tail
                return false;
            }
        }
        return true;
    }

    public void limpar(){
        head = new ElementoGenerico<TipoG> (null, null);
        tail = new ElementoGenerico<TipoG> (null, null);
    }

    public void inverter(){
        ListaGenerica<TipoG> novaLista = clone();  //cria uma lista temporaria clone desta
        limpar();
            for(int i=0; i<novaLista.tamanho();i++){    //insere os elementos da lista clone ao contrario
                this.inserirInicio(novaLista.get(i).getData());
            }
    }

    public ListaGenerica<TipoG> clone(){   //cria clone da lista
        ListaGenerica<TipoG> novaLista = new ListaGenerica<>();
            for(int i=0; i<this.tamanho();i++){
                novaLista.inserirFim(this.get(i).getData());    //adiciona os elementos um por um
            }
            return novaLista;
    }

    public TipoG removerPorPosicao(int i) throws Exception{
        TipoG lixo =get(i).getData();
        this.remover(lixo); //pega o elemento da posicao e remove-o
        return lixo;
    }

    public void ordenarLista() throws Exception{
    
    	ElementoGenerico<TipoG> ptr= head.getNext().getNext();
    	ElementoGenerico<TipoG> prevPtr=head.getNext();
    	ElementoGenerico<TipoG> prevPrevPtr=head;
        while(ptr!=null){
            ptr= head.getNext().getNext();  //segundo elemento
            prevPtr=head.getNext();         //primeiro elemento
            prevPrevPtr=head;               //head
            while(ptr!=tail.getNext()){
                if(ptr.compararElementos(prevPtr)){
                	ElementoGenerico<TipoG> aux = new ElementoGenerico<>(ptr.getData(), ptr.getNext());  //
                    ptr.setNext(prevPtr);                                       //
                    prevPrevPtr.setNext(ptr);                                   //
                    if(prevPrevPtr==head) head.setNext(ptr);                    //trocando o 
                    prevPtr.setNext(aux.getNext());                             //prt e prevPtr
                    aux = ptr;                                                  //de lugar
                    ptr = prevPtr;                                              //
                    prevPtr = aux;                                              //
                    break;                                                      //
                } 
                ptr = ptr.getNext();
                prevPtr = prevPtr.getNext();
                prevPrevPtr = prevPrevPtr.getNext();        
                          
            }
            if(ptr==tail.getNext() && ptr.compararElementos(prevPtr)){   //se o tail for menor que o 
                ptr.setNext(head.getNext());                                    //penultimo item 
                head.setNext(ptr);                                              //o tail eh mandado para a
                tail.setNext(prevPtr);                                          //primeira posicao
                prevPtr.setNext(null);                                     //e o while eh continuado
            } else if(ptr==tail.getNext() && prevPtr.compararElementos(ptr)){   
                break;  //caso o tail seja o maior entao o loop acaba
            }
        }
    }

    public void inserirOrdenado(TipoG item){
        inserirInicio(item);
        try {
            ordenarLista();
        } catch (Exception e) {
            System.out.println("Não pode ordenar a lista\n\n"+e);
        }
    }
    
    public String imprimir() {
    	String a ="";
    	for(int i=0; i<this.tamanho(); i++) {
    		a+=this.get(i).getData()+" ";
    	}
    	return a;
    }
}
