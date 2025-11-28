import java.util.Scanner;

public class JogoDeCartas {
    
    private static void criarBaralhoInicial(DequeCartas deque) {
        String[] naipes = {"Copas", "Ouros", "Espadas", "Paus"};
        String[] valores = {"Ás", "2", "3", "Rei", "Dama"};
        
        for (String valor : valores) {
            for (String naipe : naipes) {
                deque.inserirFim(new Carta(valor, naipe));
            }
        }
        System.out.println("Deck inicial criado (20 cartas).");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DequeCartas baralho = new DequeCartas();
        criarBaralhoInicial(baralho);
        int opcao;

        System.out.println("----------------------------------------------");
        System.out.println(" Simulador de Jogo de Cartas (Deque)");
        System.out.println("----------------------------------------------");

        do {
            System.out.println("\n--- Menu do Jogo ---");
            System.out.println("1. Comprar Carta do Topo (removerInicio)");
            System.out.println("2. Descartar Carta (inserirFim)");
            System.out.println("3. Remover Carta do Fundo (removerFim)");
            System.out.println("4. Adicionar Carta ao Topo (inserirInicio)");
            System.out.println("5. Visualizar Topo (frente) e Fundo (tras)");
            System.out.println("6. Embaralhar Baralho (Inverter)");
            System.out.println("7. Exibir Baralho Completo");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println(" Opção inválida.");
                scanner.nextLine();
                opcao = 0;
            }

            try {
                switch (opcao) {
                    case 1:
                        Carta comprada = baralho.removerInicio();
                        System.out.println("Comprada (Topo): **" + comprada + "**");
                        break;

                    case 2:
                        System.out.print("Digite o valor da carta descartada (ex: 5): ");
                        String valDesc = scanner.nextLine();
                        System.out.print("Digite o naipe (ex: Ouros): ");
                        String naipeDesc = scanner.nextLine();
                        baralho.inserirFim(new Carta(valDesc, naipeDesc));
                        System.out.println(" Carta descartada (adicionada ao fim).");
                        break;

                    case 3:
                        Carta removidaFim = baralho.removerFim();
                        System.out.println("Removida do Fundo: **" + removidaFim + "**");
                        break;
                        
                    case 4:
                        System.out.print("Digite o valor da carta (ex: Curinga): ");
                        String valTopo = scanner.nextLine();
                        System.out.print("Digite o naipe (ex: Extra): ");
                        String naipeTopo = scanner.nextLine();
                        baralho.inserirInicio(new Carta(valTopo, naipeTopo));
                        System.out.println(" Carta adicionada ao topo.");
                        break;

                    case 5:
                        System.out.println("\n Topo (Início): **" + baralho.frente() + "**");
                        System.out.println(" Fundo (Fim): **" + baralho.tras() + "**");
                        break;

                    case 6:
                        baralho.embaralhar();
                        break;

                    case 7:
                        baralho.exibirBaralho();
                        break;

                    case 8:
                        System.out.println("\nFim do Jogo. Baralho final: ");
                        baralho.exibirBaralho();
                        break;

                    default:
                        if(opcao != 0) {
                            System.out.println("\n Opção desconhecida. Tente novamente.");
                        }
                        break;
                }
            } catch (RuntimeException e) {
                System.err.println("\n ERRO: " + e.getMessage());
            }

        } while (opcao != 8);

        scanner.close();
    }
}