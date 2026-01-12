package br.com.caique.atividade.de.poo.classes;

public class Main {

	public static void main(String[] args) {
		System.out.println("Bem vindo(a) ao progama!");
		
		System.out.println("");
		
		Carro carro1 = new Carro();
		Carro carro2 = new Carro("Toyota", "Toyota Van", "XXX-9898", 12, 20.7, 40.9);
		Carro carro3 = new Carro(2000);
		
		System.out.println("");
		
		Lampada lampada1 = new Lampada();
		Lampada lampada2 = new Lampada("Amarela", "LED");
		Lampada lampada3 = new Lampada(true, false);
		
		System.out.println("");
		
		Aluno aluno1 = new Aluno();
		Aluno aluno2 = new Aluno("Caique Feitosa de Aguiar", "20242011060198", 16);
		Aluno aluno3 = new Aluno(10);
		
		System.out.println("");
		
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa("Caique Feitosa de Aguair", 16, "Técnico em Informática");
		Pessoa pessoa3 = new Pessoa(0);
		
		System.out.println("");
		
		Calculadora calculadora1 = new Calculadora();
		Calculadora calculadora2 = new Calculadora("Casio FX-82", "Científica", 1982);
		Calculadora calculadora3 = new Calculadora(true);
		
	}

		

}
