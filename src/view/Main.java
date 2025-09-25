package view;

import controller.AlgBanqueiro;

public class Main {

	public static void main(String[] args) {
		int[] alocados = {5, 3, 4};
		int[] max = {7, 9, 7};
		int disponivel = 2;
		int totalRec = 14;
		
		AlgBanqueiro alg = new AlgBanqueiro(alocados, disponivel, totalRec);
		alg.calcNecessidade(max);
		
	}

}
