package br.com.caique.atividade.de.poo.classes;

public class Lampada {
	String corLampada;
	String tipoLampada;
	boolean acesa; 
	boolean apagada;
	
	Lampada(){
		System.out.println("Esta lâmpada não está cadastrada no sistema");
	}
	
	Lampada(String corLampada, String tipoLampada){
		this.corLampada = corLampada;
		this.tipoLampada = tipoLampada;
		
	}
	
	Lampada(boolean acesa, boolean apagada){
		this.acesa = acesa;
		this.apagada = apagada; 
		if (acesa = true ) {
			System.out.println("A lâmpada está acesa");
		}else{
			System.out.println("A lâmpada está apagada");
		}
		
	}

}
