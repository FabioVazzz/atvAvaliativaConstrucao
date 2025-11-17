package Principal;

import java.util.Scanner;

import Objetos.Gerenciador;

public class PrincipalConstrucao {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int opcao;
		
		do {
			System.out.println("\n=== MENU DE CONSTRUCAO ===");
            System.out.println("1 - Cadastrar funcionario");
            System.out.println("2 - Listar Funcionarios");
            System.out.println("3 - Atualizar Funcionarios");
            System.out.println("4 - Remover Funcionarios");
            System.out.println("5 - Cadastrar Construcao");
            System.out.println("6 - Listar Construcao");
            System.out.println("7 - Atualizar Construcao");
            System.out.println("8 - Remover Construcao");
            System.out.println("9 - Vincular funcionario a uma construção");
            System.out.println("10 - Listar funcionários de uma construção");
            System.out.println("11 - Listar construções de um funcionário");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();
            scan.nextLine();
            
            switch (opcao) {
			case 1:
				Gerenciador.cadastrarFuncionario();
				break;
			case 2:
				Gerenciador.listarFuncionario();
				break;
			case 3:
				Gerenciador.atualizarFuncionario();
				break;
			case 4:
				Gerenciador.removerFuncionario();
				break;
			case 5:
				Gerenciador.cadastrarConstrucao();
				break;
			case 6:
				Gerenciador.listarConstrucao();
				break;
			case 7:
				Gerenciador.atualizarConstrucao();
				break;
			case 8:
				Gerenciador.removerConstrucao();
				break;
			case 9:
				Gerenciador.vincularFuncionarioConstrucao();
				break;
			case 10:
				Gerenciador.listarFuncionariosDeConstrucao();
				break;
			case 11:
				Gerenciador.listarConstrucoesDeFuncionario();
				break;
			case 0:
				System.out.println("Saindo do sistema...");
				System.out.println("Usuário deslogado");
				break;
			default:
				System.out.println("Selecione uma opcao válida!");
				break;
			}
		} while(opcao != 0);
		
		scan.close();
	}

}
