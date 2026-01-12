package br.com.caique.atividade.de.poo.classes;

public class Carro {
	String modelo;
	String marca;
	String placa;
	int ano;
	int capacidadePassageiros;
	double capacidadeCombustivel;
	double consumoCombustivel;
	
	Carro() {
		System.out.println("Esse Carro não está cadastrado no sistema");
	
	}
	
	Carro(String modelo, String marca, String placa, int capacidadePassageiros, double capacidadeCombustivel, double consumoCombustivel){
		this.modelo = modelo;
		this.marca = marca;
		this.placa = placa;
		this.capacidadePassageiros = capacidadePassageiros;
		this.capacidadeCombustivel = capacidadeCombustivel;
	    this.consumoCombustivel = consumoCombustivel; 
	}
	
	Carro(int ano){
		this.ano = ano;
		System.out.println("O valor do ano desse carro foi guardada.");
	}

}
