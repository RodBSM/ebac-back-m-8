package br.com.rodbsm.calculadoramedias.steps.output;

import java.util.List;

public class OutputPrinter {
	public static void printResults(List<Double> notas, Double average) {
		System.out.printf("Para as %d notas inseridas: " + notas + "\n", notas.size());
		System.out.println("A média é: " + average);
	}
}
