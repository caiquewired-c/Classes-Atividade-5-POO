package br.com.caique.atividade.de.poo.classes;

public class Calculadora {
	String modeloCalculadora;
	String tipoCalculadora;
	int anoCalculadora;
	boolean operaçãoCalculadora;
	
	Calculadora(){
		System.out.println("A calculadora não está funcionando");
	}
	
	Calculadora(String modeloCalculadora, String tipoCalculadora, int anoCalculadora){
		this.modeloCalculadora = modeloCalculadora;
		this.tipoCalculadora = tipoCalculadora;
		this.anoCalculadora = anoCalculadora;	
	}
	
	Calculadora(boolean operaçãoCalculadora){
		if(operaçãoCalculadora = true) {
			System.out.println("A operação aritmética solicitada é válida e será realizada.");
		} else {
			System.out.println("A operação aritmética solicitada é invalida. Tente novamente.");
		}
	}
	


}
