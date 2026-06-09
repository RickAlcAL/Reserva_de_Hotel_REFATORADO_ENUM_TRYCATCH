package Applications.Menu;

import Entities.Enums.Condicoes;
import Entities.Hospede.Hospede;
import Entities.Pagamento.Pagamento;
import Entities.Quartos.Quartos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    Quartos quartinho = new Quartos();
    Pagamento pag = new Pagamento();

    public void menuUser() {
        Scanner sc = new Scanner(System.in);
        boolean tentativa = true;
        String nomeUsuario = "";
        int diarias = 0;

        while (tentativa) {
            System.out.println("--- Boas Vindas ---");
            System.out.println("Informe seu nome para buscar no sistema:");

            try {
                nomeUsuario = sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println(Condicoes.ERRO);
                sc.nextLine();
                continue;
            }

            System.out.println("Buscando hóspede...");
            System.out.println(Condicoes.AGUARDANDO);

            // CORREÇÃO: Buscamos o objeto retornado da lista de hóspedes
            Hospede hospedeEncontrado = quartinho.verificarNome(nomeUsuario);

            if (hospedeEncontrado == null) {
                System.out.println("Aviso: Hóspede não cadastrado na base de dados . \nTente novamente.\n");
                continue;
            }

            // Transfere os dados do hóspede achado para o objeto quartinho parar de dar 'null'
            quartinho.carregarDadosHospede(hospedeEncontrado);

            System.out.println(Condicoes.SUCESSO);
            System.out.println(quartinho.toString());

            boolean logado = true;

            while (logado) {
                System.out.println("\n--- MENU PRINCIPAL ---");
                System.out.println("1 - Ver todos os quartos");
                System.out.println("2 - Verificar meu horário de Check-in");
                System.out.println("3 - Sair / Deslogar");
                System.out.print("Escolha uma opção: ");

                try {
                    int opcao = sc.nextInt();
                    sc.nextLine(); // Limpa o buffer do scanner

                    switch (opcao) {
                        case 1:
                            quartinho.exibirQuartos();
                            System.out.print("\nDigite o número do quarto que deseja reservar: ");
                            int numQuarto = sc.nextInt();
                            sc.nextLine();

                            boolean reservadoComSucesso = quartinho.reservarQuartoPorNumero(numQuarto);

                            if (reservadoComSucesso) {
                                System.out.print("Quantas diárias deseja reservar? ");
                                try {
                                    diarias = sc.nextInt();
                                    sc.nextLine();
                                    pag.processarPagamento(sc, diarias);
                                } catch (InputMismatchException e) {
                                    System.out.println(Condicoes.ERRO);
                                    sc.nextLine(); // Limpa buffer se digitarem letras nas diárias
                                }
                            }
                            break;

                        case 2:
                            quartinho.exibirCheckIn();
                            break;

                        case 3:
                            System.out.println("Saindo do sistema... Até logo!");
                            logado = false;
                            tentativa = false;
                            break;

                        default:
                            System.out.println("Opção inválida! Tente novamente.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Opção inválida! Digite apenas números.");
                    sc.nextLine(); // Limpa o buffer para não travar o loop do menu
                }
            }
        }
        sc.close();
    }
}