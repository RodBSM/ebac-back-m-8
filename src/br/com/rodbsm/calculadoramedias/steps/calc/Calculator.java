package br.com.rodbsm.calculadoramedias.steps.calc;

import java.util.List;

public class Calculator {
	
	public Double calculateAverage(List<Double> notas) {
		Double sum = notas.stream().reduce(0.0, (a, b) -> a + b);
		return notas.isEmpty() ? 0.0 : sum / notas.size(); 
	}
}
