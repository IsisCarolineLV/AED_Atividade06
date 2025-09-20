package modelo;

public class ElementoGenerico<TipoG> {
    private TipoG data; // informacao do elemento
       private ElementoGenerico<TipoG> next; // o proximo elemento que ele esta apontando

       public ElementoGenerico(TipoG data, ElementoGenerico<TipoG> next) { // contrutor
           this.data = data;
           this.next = next;
       } // fim do construtor

       // Getters e Setters
       public TipoG getData() {
           return data;
       }

       public ElementoGenerico<TipoG> getNext() {
           return next;
       }

       public void setData(TipoG data) {
           this.data = data;
       }

       public void setNext(ElementoGenerico<TipoG> next) {
           this.next = next;
       }

       public void inserirDepois(TipoG item, ListaGenerica<TipoG> lista) {
           ElementoGenerico<TipoG> novoElemento = new ElementoGenerico<>(item, next);
           this.setNext(novoElemento);
           lista.getTail().setNext(novoElemento);
           System.out.println(lista.imprimir());
       } // fim do inserirDepois

       public void inserirAntes(TipoG item, ListaGenerica<TipoG> lista) {
           ElementoGenerico<TipoG> novoElemento = new ElementoGenerico<>(item, this);
           ElementoGenerico<TipoG> prevPtr = lista.getHead(); // vai percorrer a lista a procura do elemento que aponta para o
                                               // this
           while (prevPtr.getNext() != this) {
               prevPtr = prevPtr.getNext();
           }
           prevPtr.setNext(novoElemento);
           lista.getHead().setNext(novoElemento);
           

       } // fim do inserirAntes
       
       public boolean compararElementos(ElementoGenerico<TipoG> elemento) throws Exception{
           
            if(elemento == null) {
                throw new Exception ("Elemento null");
            }
            if(elemento.getData()!=null) {
                if(elemento.getData() instanceof String) {
                    String stringTemp1 = (String)elemento.getData();
                    String stringTemp2 = (String)this.getData();
                    return stringTemp1.compareTo(stringTemp2) > 0;
                }else if(elemento.getData() instanceof Number) {
                    Number numero1 = (Number) elemento.getData();
                    Number numero2 = (Number) this.getData();
                    if(numero1.doubleValue()>numero2.doubleValue()){
                        return true;
                    }    			
                }else if(elemento.getData() instanceof Character) {
                    Character char1 = (Character) elemento.getData();
                    Character char2 = (Character) this.getData();
                    if(char1>char2){
                        return true;
                    }			
                }else{
                    throw new Exception ("Impossivel definir prioridade");
                }
            }
        
        return false;
    }
}
