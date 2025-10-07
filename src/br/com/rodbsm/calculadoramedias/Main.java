package br.com.rodbsm.calculadoramedias;

import br.com.rodbsm.calculadoramedias.steps.calc.Calculator;
import br.com.rodbsm.calculadoramedias.steps.input.InputReceiver;
import br.com.rodbsm.calculadoramedias.steps.output.OutputPrinter;

public class Main{
	public static void main(String[] args) {
		InputReceiver input = new InputReceiver();
		Calculator calc = new Calculator();
		input.readResults();		
		Double grade = calc.calculateAverage(input.getNotas());
		OutputPrinter.printResults(input.getNotas(), grade);
	}
}