package br.com.rodbsm.calculadoramedias.steps.input;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class InputReceiver {
	private Scanner scanner;
	private List<Double> notas;
	
	public InputReceiver() {
		this.scanner = new Scanner(System.in);
		this.scanner.useLocale(Locale.US);
		startList();		
	}
	
	public void readResults(){
		int amount = 4;
//		System.out.print("Entre a quantidade de notas ou pressione enter para o padrão (4 notas): ");
//		if(this.scanner.hasNext()) {
//			int amt = this.scanner.nextInteger();
//		}
		
		for(int it = 0; it < amount; it++ ) {
			
			System.out.printf("Forneça a nota N%d: ", it + 1);
			this.notas.add(this.scanner.nextDouble());
		}
	}
	
	public List<Double> getNotas(){
		return this.notas;
	}
	
	public void startList() {
		this.notas = new ArrayList<Double>();
	}
}
