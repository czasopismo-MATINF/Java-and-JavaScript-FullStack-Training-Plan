package pl.com.matinf.courses.java.basics.labirynth;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		
		Labirynth labirynth = new Labirynth(10, 10);
		labirynth.runGenerator(0, 0);
		labirynth.printLabirynth(null);
		
		System.out.println();
		for(String string : labirynth.getLabirynthAsStringList()) {
			System.out.println(string);
		}
		
		List<Node> solution = labirynth.findSolution(0, 0);
		labirynth.printLabirynth(solution);
		
	}

}
