package PriorityQueue;

public class Main2 {
     static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();

        System.out.println("--- TESTE 1: ESTADO INICIAL ---");
        System.out.println("A fila esta vazia? " + pq.isEmpty());
        System.out.println("Tamanho: " + pq.getSize());

        System.out.println("\n--- TESTE 2: INSERCOES (ENQUEUE) ---");
        // Inserindo o primeiro elemento
        pq.enqueue(10, 3);
        System.out.println("Inseriu 10 (Prioridade 3)");

        // Inserindo elemento com MAIOR prioridade (menor número) - deve ir para a FRENTE
        pq.enqueue(20, 1);
        System.out.println("Inseriu 20 (Prioridade 1) -> Esperado na frente");

        // Inserindo elemento com MENOR prioridade (maior número) - deve ir para o FIM
        pq.enqueue(30, 5);
        System.out.println("Inseriu 30 (Prioridade 5) -> Esperado no fim");

        // Inserindo no MEIO da fila
        pq.enqueue(40, 2);
        System.out.println("Inseriu 40 (Prioridade 2) -> Esperado no meio");

        // Inserindo com prioridade IGUAL a um existente
        pq.enqueue(50, 3);
        System.out.println("Inseriu 50 (Prioridade 3) -> Esperado apos o outro de prioridade 3");

        System.out.println("\nEstado atual da fila:");
        pq.printValues();
        // Resultado esperado: 20(1) => 40(2) => 10(3) => 50(3) => 30(5) => null

        System.out.println("\n--- TESTE 3: LEITURA E TAMANHO ---");
        System.out.println("Primeiro da fila (Peek): " + pq.peek()); // Esperado: 20
        System.out.println("Tamanho atual: " + pq.getSize()); // Esperado: 5

        System.out.println("\n--- TESTE 4: REMOCOES (DEQUEUE) ---");
        System.out.println("Removendo o primeiro elemento...");
        pq.dequeue(); // Remove o 20
        pq.printValues();
        System.out.println("Novo primeiro da fila: " + pq.peek()); // Esperado: 40
        System.out.println("Tamanho apos remocao: " + pq.getSize()); // Esperado: 4

        System.out.println("\n--- TESTE 5: ESVAZIANDO A FILA ---");
        while (!pq.isEmpty()) {
            System.out.println("Atendendo e removendo: " + pq.peek());
            pq.dequeue();
        }

        System.out.println("\nA fila esta vazia agora? " + pq.isEmpty());
        System.out.println("Tamanho final: " + pq.getSize());
    }
}