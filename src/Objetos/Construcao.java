package Objetos;

import java.util.ArrayList;

public class Construcao {
	private int id;
	private String nomeObra;
	private String endereco;
	private String dataInicio;
	private static ArrayList<Funcionario> equipe = new ArrayList<>();
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		if(id >= 0) {
			this.id = id;
		}
	}
	
	public String getNomeObra() {
		return nomeObra;
	}
	
	public void setNomeObra(String nomeObra) {
		if(nomeObra != null && !nomeObra.isBlank()) {
			this.nomeObra = nomeObra;
		}
	}
	
	public String getEndereco() {
		return endereco;
	}
	
	public void setEndereco(String endereco) {
		if(endereco != null && !endereco.isBlank()) {
			this.endereco = endereco;
		}
	}
	
	public String getDataInicio() {
		return dataInicio;
	}
	
	public void setDataInicio(String dataInicio) {
		if(dataInicio != null && !dataInicio.isBlank()) {
			this.dataInicio = dataInicio;
		}
	}
	
	public void mostrarConstrucao() {
		System.out.printf("\nO id da obra é: %d - O nome da obra é: %s - O endereço da obra é: %s - A data de inicio da obra é: %s", id, nomeObra, endereco, dataInicio);
	}
	
	public void adicionarFuncionario(Funcionario f) {
		equipe.add(f);
	}
	
	public void removerFuncionarioObra(Funcionario f) {
		equipe.remove(f);
	}
	
	public ArrayList<Funcionario> getFuncionariosDaObra(){ 
		return equipe;
	}
	
}
