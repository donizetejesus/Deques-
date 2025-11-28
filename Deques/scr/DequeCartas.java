class NoCarta {
    Carta dado;
    NoCarta anterior;
    NoCarta proximo;

    public NoCarta(Carta dado) {
        this.dado = dado;
        this.anterior = null;
        this.proximo = null;
    }
}


class DequeCartas {
    private NoCarta cabeca; 
    private NoCarta cauda;  
    private int tamanho;

    public DequeCartas() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

  
    public boolean estaVazio() {
        return cabeca == null;
    }


    public void inserirInicio(Carta carta) {
        NoCarta novoNo = new NoCarta(carta);
        if (estaVazio()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.proximo = cabeca;
            cabeca.anterior = novoNo;
            cabeca = novoNo;
        }
        tamanho++;
    }


    public void inserirFim(Carta carta) {
        NoCarta novoNo = new NoCarta(carta);
        if (estaVazio()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.anterior = cauda;
            cauda.proximo = novoNo;
            cauda = novoNo;
        }
        tamanho++;
    }


    public Carta removerInicio() {
        if (estaVazio()) {
            throw new RuntimeException("Baralho vazio. Não é possível remover do início.");
        }
        Carta cartaRemovida = cabeca.dado;
        cabeca = cabeca.proximo;
        
        if (cabeca != null) {
            cabeca.anterior = null;
        } else {
            cauda = null;
        }
        tamanho--;
        return cartaRemovida;
    }

   
    public Carta removerFim() {
        if (estaVazio()) {
            throw new RuntimeException("Baralho vazio. Não é possível remover do fim.");
        }
        Carta cartaRemovida = cauda.dado;
        cauda = cauda.anterior;

        if (cauda != null) {
            cauda.proximo = null;
        } else {
            cabeca = null;
        }
        tamanho--;
        return cartaRemovida;
    }

    
    public Carta frente() {
        if (estaVazio()) {
            throw new RuntimeException("Baralho vazio. Não há carta no início.");
        }
        return cabeca.dado;
    }

   
    public Carta tras() {
        if (estaVazio()) {
            throw new RuntimeException("Baralho vazio. Não há carta no fim.");
        }
        return cauda.dado;
    }

    public void exibirBaralho() {
        if (estaVazio()) {
            System.out.println("O baralho está vazio.");
            return;
        }
        NoCarta atual = cabeca;
        System.out.println("\n--- Cartas no Baralho (Início -> Fim) ---");
        int contador = 1;
        while (atual != null) {
            System.out.printf("[%d] %s\n", contador++, atual.dado.toString());
            atual = atual.proximo;
        }
        System.out.println("----------------------------------------");
    }
    
   
    public void embaralhar() {
        if (tamanho <= 1) {
            System.out.println("Apenas uma ou nenhuma carta. Sem necessidade de embaralhar.");
            return;
        }
        
      
        NoCarta atual = cabeca;
        NoCarta temp = null;
        
        
        while (atual != null) {
            temp = atual.proximo;
            atual.proximo = atual.anterior;
            atual.anterior = temp;
            atual = atual.anterior; 
        }
        
        
        temp = cabeca;
        cabeca = cauda;
        cauda = temp;
        
        System.out.println("🔄 Baralho embaralhado (ordem invertida)!");
    }
}