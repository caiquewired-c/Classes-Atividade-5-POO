package br.com.caique.atividade.de.poo.classes;

public class Pessoa {
	String nome;
	int idade;
	double salarioAnual;
	String profissao;
	
	Pessoa(){
		System.out.println("Este cidadão não está cadastrado no nosso sistema.");	
	}

	Pessoa(String nome, int idade, String profissao){
		this.nome = nome;
		this.idade = idade;
		this.profissao = profissao;
	}
	
	Pessoa(double salarioAnual){
		if (salarioAnual <= 60000.00) {
			System.out.println("Essa pessoa não paga imposto de renda.");
		} else if (salarioAnual <= 88200.00) {
			System.out.println("Essa pessoa tem desconto no imposto de renda.");
		} else {
			System.out.println("Essa pessoa paga imposto de renda.");
		}
	}
}
