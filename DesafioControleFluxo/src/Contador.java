import java.util.Scanner;
public class Contador {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try (Scanner terminal = new Scanner(System.in)) {
            System.out.println("Digite o primeiro parametro ");
            int parametroUm = terminal.nextInt();
            System.out.println("Digite o segundo parametro ");
            int parametroDois = terminal.nextInt();

            // ...existing code...
            try {
                //chamando o método contendo a lógica de contagem
                contar(parametroUm, parametroDois);
            
            } catch (ParametrosInvalidosException e) {
                //tratando a exceção
                System.out.println("Erro: " + e.getMessage());
            
            }
        }
    } 

    static void contar(int parametroUm, int parametroDois ) throws ParametrosInvalidosException {
        //validar se parametroUm é MAIOR que parametroDois e lançar a exceção
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }
        int contagem = parametroDois - parametroUm;
        for (int i = 0; i <= contagem; i++) {
            System.out.println(parametroUm + i);
        }

    }
}
