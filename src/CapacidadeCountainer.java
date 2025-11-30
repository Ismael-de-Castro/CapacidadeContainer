import java.util.Scanner;

public class CapacidadeCountainer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double pesomax;
        double pesoembarcado = 0;
        int quantidadeTotalItens = 0;

        System.out.print("Digite a capacidade máxima do container (em kg): ");
        pesomax = scanner.nextDouble();

        double pesounitario = 0;

      
        while (pesounitario >= 0 && pesoembarcado < pesomax) {
            System.out.print("\nDigite o peso do item (kg) [negativo para encerrar]: ");
            pesounitario = scanner.nextDouble();

            
            if (pesounitario >= 0 && pesoembarcado < pesomax) {
                System.out.print("Digite a quantidade de itens: ");
                int quantidade = scanner.nextInt();

                double pesoTotalItem = pesounitario * quantidade;

                if (pesoembarcado + pesoTotalItem > pesomax) {
                    System.out.println(" Não é possível embarcar esses itens. Excederia a capacidade do container.");
                } else {
                    pesoembarcado += pesoTotalItem;
                    quantidadeTotalItens += quantidade;

                    double percentualAtual = (pesoembarcado / pesomax) * 100;

                    System.out.printf(" Capacidade total do container: %.2f kg\n", pesomax);
                    System.out.printf(" Peso total embarcado: %.2f kg (%.2f%%)\n", pesoembarcado, percentualAtual);

                    if (percentualAtual >= 80) {
                        System.out.println(" Embarque autorizado até o momento.");
                    } else {
                        System.out.println(" Embarque ainda não autorizado.");
                    }

                    if (pesoembarcado == pesomax) {
                        System.out.println(" Capacidade máxima atingida. Embarque encerrado.");
                    }
                }
            }
        }

        // Finalização
        System.out.println("\n FINALIZAÇÃO DO EMBARQUE");
        System.out.printf("Peso total embarcado: %.2f kg\n", pesoembarcado);
        System.out.println("Quantidade total de itens: " + quantidadeTotalItens);

        double percentualFinal = (pesoembarcado / pesomax) * 100;
        if (percentualFinal >= 80) {
            System.out.println(" Embarque autorizado.");
        } else {
            System.out.println(" Embarque não autorizado por peso insuficiente.");
        }

        scanner.close();
    }
}
