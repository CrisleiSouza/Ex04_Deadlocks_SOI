package controller;

public class AlgBanqueiro {
	
	private int totalRec;
	private int disponivel;
	private int[] alocado;
	private int [] necessario;
	
	public AlgBanqueiro(int[] alocado, int disponivel, int totalRec) {
		this.disponivel = disponivel;
		this.alocado = alocado;
		this.totalRec = totalRec;
		necessario = new int[3];
	}
	
	public void calcNecessidade(int[] max) {
		for (int i = 0; i < 3; i++) {
			necessario[i] = max[i] - alocado[i];
		}
		processos();
	}
	
	private void processos() {
		int s = 0;
		int[] seqProc = {-1, -1, -1};
		boolean[] processados = {false, false, false};
		
		for (int ctg = 0; ctg < 3; ctg++) {
			for (int i = 0; i < 3; i++) {
				if (necessario[i] <= disponivel && necessario[i] != 0) {
					disponivel -= necessario[i];
					alocado[i] += necessario[i];
					
					necessario[i] = 0;
					disponivel += alocado[i];
					alocado[i] = 0;
					
					processados[i] = true;
					seqProc[s] = i;
					s++;
					i = -1;
				}
			}
		}
		
		if (disponivel == totalRec) {
			System.out.println("Estado seguro!");
			mostraSeq(seqProc);
		} else {
			System.out.println("Estado inseguro!");
			mostraDeadlock(processados);
		}
	}
	
	private void mostraSeq(int[] seq) {
		System.out.println("Possível resolução: ");
		for (int i = 0; i < 3; i++) {
			if (seq[i] != (-1)) {
				System.out.println("Processo " + (seq[i] + 1));
			}
		}
	}
	
	private void mostraDeadlock(boolean[] processado) {
		System.out.println("Deadlock dado em: ");
		for (int i = 0; i < 3; i++) {
			if (processado[i] == false) {
				System.out.println("Processo " + (i + 1));
			}
		}
	}
}
