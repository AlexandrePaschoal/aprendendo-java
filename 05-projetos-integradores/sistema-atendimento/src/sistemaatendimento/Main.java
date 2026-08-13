package sistemaatendimento;

import java.util.*;

    // ==========================
    // Exceções personalizadas
    // ==========================
    class FilaVaziaException extends Exception {
        public FilaVaziaException(String msg) {
            super(msg);
        }
    }

    class ClienteNaoEncontradoException extends Exception {
        public ClienteNaoEncontradoException(String msg) {
            super(msg);
        }
    }

    // ==========================
    // Interface e classes de domínio (OO)
    // ==========================
    interface Atendivel {
        void atender();
    }

    class Cliente implements Atendivel {
        private int id;
        private String nome;
        private boolean preferencial;

        public Cliente(int id, String nome, boolean preferencial) {
            this.id = id;
            this.nome = nome;
            this.preferencial = preferencial;
        }

        public int getId() {
            return id;
        }

        public String getNome() {
            return nome;
        }

        public boolean isPreferencial() {
            return preferencial;
        }

        @Override
        public void atender() {
            System.out.println("Atendendo cliente: " + nome + (preferencial ? " (PREFERENCIAL)" : ""));
        }

        @Override
        public String toString() {
            return "Cliente{id=" + id + ", nome='" + nome + "', preferencial=" + preferencial + "}";
        }
    }

    // ==========================
    // Árvore binária de busca (Arvore)
    // ==========================
    class NoCliente {
        Cliente cliente;
        NoCliente esq;
        NoCliente dir;

        public NoCliente(Cliente cliente) {
            this.cliente = cliente;
        }
    }

    class ArvoreClientes {
        private NoCliente raiz;

        public void inserir(Cliente c) {
            raiz = inserirRec(raiz, c);
        }

        private NoCliente inserirRec(NoCliente atual, Cliente c) {
            if (atual == null) {
                return new NoCliente(c);
            }
            if (c.getId() < atual.cliente.getId()) {
                atual.esq = inserirRec(atual.esq, c);
            } else if (c.getId() > atual.cliente.getId()) {
                atual.dir = inserirRec(atual.dir, c);
            } else {
                // id duplicado – aqui poderíamos decidir o que fazer
            }
            return atual;
        }

        public Cliente buscar(int id) throws ClienteNaoEncontradoException {
            NoCliente no = buscarRec(raiz, id);
            if (no == null) {
                throw new ClienteNaoEncontradoException("Cliente com id " + id + " não encontrado na árvore.");
            }
            return no.cliente;
        }

        private NoCliente buscarRec(NoCliente atual, int id) {
            if (atual == null) return null;
            if (id == atual.cliente.getId()) return atual;
            if (id < atual.cliente.getId()) return buscarRec(atual.esq, id);
            return buscarRec(atual.dir, id);
        }

        public void emOrdem() {
            emOrdemRec(raiz);
        }

        private void emOrdemRec(NoCliente atual) {
            if (atual != null) {
                emOrdemRec(atual.esq);
                System.out.println(atual.cliente);
                emOrdemRec(atual.dir);
            }
        }
    }

    // ==========================
    // Fila de atendimento (Fila)
    // ==========================
    class FilaAtendimento {
        // Usando LinkedList como Fila (Queue)
        private Queue<Cliente> fila = new LinkedList<>();

        public void entrarNaFila(Cliente c) {
            fila.offer(c);
        }

        public Cliente proximo() throws FilaVaziaException {
            Cliente c = fila.poll();
            if (c == null) {
                throw new FilaVaziaException("Não há clientes na fila.");
            }
            return c;
        }

        public boolean estaVazia() {
            return fila.isEmpty();
        }

        public int tamanho() {
            return fila.size();
        }
    }

    // ==========================
    // Pilha de operações (Pilha)
    // ==========================
    class PilhaOperacoes {
        // Usando Stack para representar pilha de operações
        private Stack<String> operacoes = new Stack<>();

        public void registrarOperacao(String descricao) {
            operacoes.push(descricao);
        }

        public String desfazerOperacao() {
            if (operacoes.isEmpty()) {
                return "Nenhuma operação para desfazer.";
            }
            return operacoes.pop();
        }

        public void listarOperacoes() {
            System.out.println("Histórico de operações (da base para o topo):");
            for (String op : operacoes) {
                System.out.println(" - " + op);
            }
        }
    }

    // ==========================
    // Lista de clientes (Lista)
    // ==========================
    class CadastroClientes {
        // Usando ArrayList como Lista
        private List<Cliente> clientes = new ArrayList<>();

        public void adicionarCliente(Cliente c) {
            clientes.add(c);
        }

        public List<Cliente> getTodos() {
            return Collections.unmodifiableList(clientes);
        }

        public Cliente buscarPorId(int id) {
            for (Cliente c : clientes) {
                if (c.getId() == id) return c;
            }
            return null;
        }
    }

    // ==========================
    // Uso de vetores (arrays)
    // ==========================
    class RelatorioDiario {
        // 0 = atendimentos normais, 1 = preferenciais
        private int[] atendimentosPorTipo = new int[2];

        public void registrarAtendimento(boolean preferencial) {
            if (preferencial) {
                atendimentosPorTipo[1]++;
            } else {
                atendimentosPorTipo[0]++;
            }
        }

        public void imprimirResumo() {
            System.out.println("=== Relatório diário (usando array) ===");
            System.out.println("Atendimentos normais:      " + atendimentosPorTipo[0]);
            System.out.println("Atendimentos preferenciais: " + atendimentosPorTipo[1]);
        }
    }

    // ==========================
    // Classe principal (main)
    // ==========================
    public class  Main {

        public static void main(String[] args) {

            // --------- Criação das estruturas ---------
            CadastroClientes cadastro = new CadastroClientes();   // Lista
            FilaAtendimento fila = new FilaAtendimento();         // Fila
            PilhaOperacoes historico = new PilhaOperacoes();      // Pilha
            ArvoreClientes arvore = new ArvoreClientes();         // Árvore
            RelatorioDiario relatorio = new RelatorioDiario();    // Vetor (array)

            // --------- Cadastro inicial de clientes (Lista + Árvore) ---------
            Cliente c1 = new Cliente(10, "Ana", false);
            Cliente c2 = new Cliente(5, "Bruno", true);
            Cliente c3 = new Cliente(20, "Carla", false);

            cadastro.adicionarCliente(c1);
            cadastro.adicionarCliente(c2);
            cadastro.adicionarCliente(c3);

            arvore.inserir(c1);
            arvore.inserir(c2);
            arvore.inserir(c3);

            System.out.println("=== Clientes cadastrados (Lista) ===");
            for (Cliente c : cadastro.getTodos()) {
                System.out.println(c);
            }

            System.out.println("\n=== Clientes na árvore (em ordem) ===");
            arvore.emOrdem();

            // --------- Simulação de fila de atendimento (Fila) ---------
            fila.entrarNaFila(c2); // preferencial
            fila.entrarNaFila(c1);
            fila.entrarNaFila(c3);

            System.out.println("\n=== Iniciando atendimento (Fila) ===");

            while (!fila.estaVazia()) {
                try {
                    Cliente proximo = fila.proximo(); // pode lançar FilaVaziaException
                    // Polimorfismo via interface Atendivel
                    proximo.atender();

                    // registra no relatório (array)
                    relatorio.registrarAtendimento(proximo.isPreferencial());

                    // registra operação na pilha
                    historico.registrarOperacao("Atendimento realizado para " + proximo.getNome());
                } catch (FilaVaziaException e) {
                    // Tratamento de exceção
                    System.err.println("Erro ao atender: " + e.getMessage());
                }
            }

            // Tentativa de tirar alguém de uma fila vazia para demonstrar exceção
            System.out.println("\n=== Testando exceção de fila vazia ===");
            try {
                fila.proximo(); // aqui deve lançar
            } catch (FilaVaziaException e) {
                System.err.println("Exceção capturada: " + e.getMessage());
            }

            // --------- Busca na árvore com exceção customizada ---------
            System.out.println("\n=== Busca de clientes na árvore (com exceção) ===");
            try {
                Cliente encontrado = arvore.buscar(10);
                System.out.println("Encontrado: " + encontrado);
            } catch (ClienteNaoEncontradoException e) {
                System.err.println(e.getMessage());
            }

            try {
                // id inexistente para disparar exceção
                Cliente naoExiste = arvore.buscar(999);
                System.out.println(naoExiste);
            } catch (ClienteNaoEncontradoException e) {
                System.err.println("Erro de busca: " + e.getMessage());
            }

            // --------- Uso da pilha de operações ---------
            System.out.println("\n=== Histórico de operações (Pilha) ===");
            historico.listarOperacoes();
            System.out.println("Desfazendo última operação: " + historico.desfazerOperacao());
            System.out.println("Desfazendo outra operação: " + historico.desfazerOperacao());
            System.out.println("Desfazendo outra operação: " + historico.desfazerOperacao());
            System.out.println("Desfazendo outra (pilha vazia): " + historico.desfazerOperacao());

            // --------- Relatório diário usando array ---------
            System.out.println();
            relatorio.imprimirResumo();
        }
    }




