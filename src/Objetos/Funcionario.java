package Objetos;

public class Funcionario {
	private int id;
	private String nome;
	private String cargo;
	private double salario;
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id >= 0) {
			this.id = id;
		}
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()){
			this.nome = nome;
		}
	}
	
	public String getCargo() {
		return cargo;
	}
	
	public void setCargo(String cargo) {
		if(nome != null && !nome.isBlank()) {
			this.cargo = cargo;
		}	
	}
	
	public double getSalario() {
		return salario;
	}
	
	public void setSalario(double salario) {
		if(salario >= 0) {
			this.salario = salario;
		}
	}
	
	public void mostrarFuncionario() {
		System.out.printf("\nO id do funcionario é: %d - O nome do funcionario é: %s - O cargo do funcionario é: %s - O salario do funcionario é: %.2f", id, nome, cargo, salario);
	}
}