import java.util.Scanner;

public class GerenciadorClinica {

    public static int menu(Scanner leitor) {
        System.out.println("==================================================");
        System.out.println("1 - Adicionar novo paciente à fila");
        System.out.println("2 - Atender próximo paciente");
        System.out.println("3 - Exibir fila de atendimento");
        System.out.println("4 - Exibir histórico de atendimentos");
        System.out.println("0 - Sair");
        System.out.println("==================================================");
        System.out.print("Escolha uma opção: ");

        while (!leitor.hasNextInt()) {
            System.out.println("Digite apenas números válidos!");
            leitor.next();
            System.out.print("Escolha uma opção: ");
        }
        return leitor.nextInt();
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();

        int opcao;
        do {
            opcao = menu(leitor);
            if (opcao == 1) {
                leitor.nextLine();
                System.out.print("Nome: ");
                String nome = leitor.nextLine();

                int idade;
                while (true) {
                    System.out.print("Idade: ");
                    if (leitor.hasNextInt()) {
                        idade = leitor.nextInt();
                        leitor.nextLine();
                        break;
                    } else {
                        System.out.println("Digite um número válido para idade!");
                        leitor.next();
                    }
                }

                System.out.print("Sintoma: ");
                String sintoma = leitor.nextLine();

                Paciente p = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(p);
                System.out.println("Paciente adicionado com sucesso!");

            } else if (opcao == 2) {
                Paciente atendido = fila.atenderPaciente();
                if (atendido != null) {
                    System.out.println("Atendendo: " + atendido.exibirInfo());
                    historico.adicionarAoHistorico(atendido);
                } else {
                    System.out.println("Nenhum paciente na fila.");
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema...");
            } else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }
}
