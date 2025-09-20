package visao;
/* ***************************************************************
* Autor............: Isis Caroline Lima Viana
* Matricula........: 202410016
* Inicio...........: 17/04/2025
* Ultima alteracao.: 17/04/2025
* Nome.............: Principal.java
* Funcao...........: O programa consiste em um simulador de atendimento de 
* pacientes em um pronto-socorro. Cada paciente eh classificado com base na 
* gravidade do seu caso(verde, amarelo ou vermelho) e direcionado para uma 
* para uma das tres filas. 

*************************************************************** */

public class Principal {

	public static void main(String[] args) {
		InterfaceVisual tela = new InterfaceVisual();
		tela.criarTela();
    }

}
