package Objetos;

import java.util.ArrayList;
import java.util.Scanner;

public class Gerenciador {
	static Scanner scan =  new Scanner(System.in);
	private static ArrayList<Construcao> construcao = new ArrayList<>();
	private static ArrayList<Funcionario> funcionarios = new ArrayList<>();
	private static int proxFuncionario = 1;
	private static int proxConstrucao = 1;
	
	public static void cadastrarFuncionario() {
		Funcionario newFuncionario = new Funcionario();
		
		System.out.println("Insira o nome de um funcionario: ");
		newFuncionario.setNome(scan.nextLine());
		
		System.out.println("Insira o cargo desse funcionario: ");
		newFuncionario.setCargo(scan.nextLine());
		
		System.out.println("Insira o salário desse funcionario: ");
		newFuncionario.setSalario(scan.nextDouble());
		scan.nextLine();
		
		if(newFuncionario.getId() >= 0) {
			newFuncionario.setId(proxFuncionario++);
			funcionarios.add(newFuncionario);
			System.out.println("Funcionario adicionado com sucesso!");
		}
		
	}
	
	public static void removerFuncionario() {
		listarFuncionario();
		System.out.println("\nQual funcionario deseja remover da lista de funcionarios: (posicao)");
		int escolha = scan.nextInt();
		scan.nextLine();
		
		if(escolha > funcionarios.size()) {
			System.out.println("Este funcionario não existe");
			return;
		}
		funcionarios.remove(escolha - 1);
		System.out.println("Funcionario removido!");
		
	}
	
	public static void listarFuncionario() {
		if(funcionarios.isEmpty()) {
			System.out.println("Não existe funcionario");
		} else {
			System.out.println("Funcionarios cadastrados: ");
			for (Funcionario f : funcionarios) {
				f.mostrarFuncionario();
			}
		}
	}
	
	public static void atualizarFuncionario() {
			listarFuncionario();
			System.out.println("\nDigite o id do usuário que deseja alterar: ");
			int id = scan.nextInt();
			scan.nextLine();
			
			
			Funcionario alterar = null;
			for (Funcionario f : funcionarios) {
				if(f.getId() == id) {
					alterar = f;
					break;
				}
			}
			
			System.out.println("Nome atual: " + alterar.getNome());
			System.out.println("Qual o novo nome do funcionario: ");
			alterar.setNome(scan.nextLine());
			
			System.out.println("Cargo atual: " + alterar.getCargo());
			System.out.println("Qual o novo cargo do funcionario: ");
			alterar.setCargo(scan.nextLine());
			
			System.out.println("Salario atual: " + alterar.getSalario());
			System.out.println("Qual o novo salário do funcionario: ");
			alterar.setSalario(scan.nextInt());
			scan.nextLine();
			
			System.out.println("Funcionario atualizado com sucesso!");
	}
	
	public static void cadastrarConstrucao() {
		Construcao newConstrucao = new Construcao();
		
		System.out.println("Insira o nome da construção: ");
		newConstrucao.setNomeObra(scan.nextLine());
		
		System.out.println("Insira o endereço da obra: ");
		newConstrucao.setEndereco(scan.nextLine());
		
		System.out.println("Insira a data de inicio da obra: ");
		newConstrucao.setDataInicio(scan.nextLine());
		
		if(newConstrucao.getId() >= 0) {
			newConstrucao.setId(proxConstrucao++);
			construcao.add(newConstrucao);
			System.out.println("Construção adicionada com sucesso!");
		}
		
	}
	
	public static void listarConstrucao() {
		if(construcao.isEmpty()) {
			System.out.println("Não existe construcão!");
		} else {
			System.out.println("\nConstruções cadastradas: ");
			for (Construcao c : construcao) {
				c.mostrarConstrucao();
			}
		}
	}
	
	public static void removerConstrucao() {
		listarConstrucao();
		System.out.println("\nQual construção deseja remover da lista de construções: (posicao)");
		int escolha = scan.nextInt();
		scan.nextLine();
		
		if(escolha > construcao.size()) {
			System.out.println("Construção não existe!");
		}
		
		construcao.remove(escolha - 1);
		System.out.println("Construcao Removida com sucesso!");
	}
	
	public static void atualizarConstrucao() {
		listarConstrucao();
		System.out.println("\nDigite o id da construcao que deseja alterar: ");
		int id = scan.nextInt();
		scan.nextLine();
		
		
		Construcao alterar = null;
		for (Construcao f : construcao) {
			if(f.getId() == id) {
				alterar = f;
				break;
			}
		}
		
		System.out.println("Nome atual: " + alterar.getNomeObra());
		System.out.println("Qual o novo nome da Construcao: ");
		alterar.setNomeObra(scan.nextLine());
		
		System.out.println("Endereco atual: " + alterar.getEndereco());
		System.out.println("Qual o novo endereco da Construcao: ");
		alterar.setEndereco(scan.nextLine());
		
		System.out.println("Data de Inicio da obra atual: " + alterar.getDataInicio());
		System.out.println("Qual a nova data de Inicio: ");
		alterar.setDataInicio(scan.nextLine());
		
		System.out.println("Construcao atualizado com sucesso!");
	}
	
	public static void vincularFuncionarioConstrucao() {
		 listarFuncionario();
		 System.out.println("\nDigite o id do funcionario que deseja vincular:");
		 int idFuncionario = scan.nextInt();
		 scan.nextLine();
		 
		 Funcionario funcionarioEscolhido = null;
		 for (Funcionario f : funcionarios) {
			if(f.getId() == idFuncionario) {
				funcionarioEscolhido = f;
				break;
			}
		}
		 
		 listarConstrucao();
		 System.out.println("\nDigite o id da construção que deseja vincular o funcionário: ");
		 int idConstrucao = scan.nextInt();
		 scan.nextLine();
		 
		 Construcao construcaoEscolhida = null;
		 for (Construcao c : construcao) {
			if(c.getId() == idConstrucao) {
				construcaoEscolhida = c;
				break;
			}
		}
		 
		 construcaoEscolhida.adicionarFuncionario(funcionarioEscolhido);
		 System.out.println("Funcionario vinculado com sucesso!");
	}
	
	public static void listarFuncionariosDeConstrucao() {
		listarConstrucao();
		System.out.println("\nDigite o id da construcao: ");
		int id = scan.nextInt();
		scan.nextLine();
		
		Construcao obra = null;
		for (Construcao c : construcao) {
			if(c.getId() == id) {
				obra = c;
				break;
			}
		}
		
		System.out.println("\nFuncionarios dessa construcao: ");
		if(obra.getFuncionariosDaObra().isEmpty()) {
			System.out.println("Nenhum funcionario vinculado!");
		} else {
			for (Funcionario f : obra.getFuncionariosDaObra()) {
				f.mostrarFuncionario();
			}
		}
	}
	
	public static void listarConstrucoesDeFuncionario() {
		listarFuncionario();
		System.out.println("\nDigite o id do funcionarios que deseja consultar suas construções: ");
		int id = scan.nextInt();
		scan.nextLine();
		
		Funcionario funcionarioE = null;
		for (Funcionario f : funcionarios) {
			if(f.getId() == id) {
				funcionarioE = f;
				break;
			}
		}
		
		System.out.println("\nConstruções onde o funcionario escolhido está trabalhando: ");
		
		for (Construcao c : construcao) {
			if(c.getFuncionariosDaObra().contains(funcionarioE)) {
				c.mostrarConstrucao();
				break;
			}
		}
		
	}
		
}
