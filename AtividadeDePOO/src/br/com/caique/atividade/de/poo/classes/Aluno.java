package br.com.caique.atividade.de.poo.classes;

public class Aluno {
	String nome;
	String matricula;
	int idade;
	int nota;
	
	Aluno(){
		System.out.println("Este aluno não estuda mais nesta instituição");
	}

	Aluno(String nome, String matricula, int idade){
		this.nome = nome;
		this.matricula = matricula;
		this.idade = idade;
	}
	
	Aluno(int nota){
		if (nota <6) {
			System.out.println("O aluno foi reprovado");
		} else if (nota <= 10) {
			System.out.println("O aluno foi aprovado");
		} else {
			System.out.println("Insira uma nota válida entre 0 e 10");
		}
		
	}
}
