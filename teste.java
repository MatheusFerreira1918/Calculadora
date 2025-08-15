import java.util.Scanner;

public class Main {
    private static final String RESET = "\u001B[0m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String VERDE = "\u001B[32m";
    private static final String AZUL = "\u001B[34m";
    private static final String AMARELO = "\u001B[33m";
    private static final String ROXO = "\u001B[35m";
    private static final String CIANO = "\u001B[36m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
       
        exibirCabecalho();
       
        while (continuar) {
            exibirMenu();
           
            System.out.print(CIANO + "\nEscolha uma operação (1-11): " + RESET);
            int operacao = lerInteiro(scanner);
           
            if (operacao == 11) {
                continuar = false;
                System.out.println(VERDE + "\nAté logo! 👋" + RESET);
                continue;
            }
           
            double num1 = 0, num2 = 0;
           
            if (operacao != 10) {  // Todas exceto número aleatório
                System.out.print(AZUL + "Digite o número: " + RESET);
                num1 = lerDouble(scanner);
            }
           
            if (operacao == 1 || operacao == 2 || operacao == 3 || operacao == 4 || operacao == 5 || operacao == 8) {
                System.out.print(AZUL + "Digite o segundo número: " + RESET);
                num2 = lerDouble(scanner);
            }
           
            String resultado = calcular(operacao, num1, num2);
            System.out.println(VERDE + "\n🔹 RESULTADO: " + resultado + RESET);
           
            System.out.print(AMARELO + "\nPressione Enter para continuar..." + RESET);
            scanner.nextLine(); // Limpar buffer
            scanner.nextLine(); // Esperar Enter
        }
       
        scanner.close();
    }
   
    private static void exibirCabecalho() {
        System.out.println(ROXO + "=========================================" + RESET);
        System.out.println(AZUL + "🚀 " + VERDE + "SUPER CALCULADORA CIENTÍFICA" + AZUL + " 🚀" + RESET);
        System.out.println(ROXO + "=========================================" + RESET);
    }
   
    private static void exibirMenu() {
        System.out.println(CIANO + "\nMENU DE OPERAÇÕES:" + RESET);
        System.out.println(AMARELO + "1  ➕  Adição" + RESET);
        System.out.println(AMARELO + "2  ➖  Subtração" + RESET);
        System.out.println(AMARELO + "3  ✖️  Multiplicação" + RESET);
        System.out.println(AMARELO + "4  ➗  Divisão" + RESET);
        System.out.println(AMARELO + "5  💪  Potência (base^expoente)" + RESET);
        System.out.println(AMARELO + "6  🌱  Raiz Quadrada" + RESET);
        System.out.println(AMARELO + "7  ⚡  Potência de 2" + RESET);
        System.out.println(AMARELO + "8  📊  Média" + RESET);
        System.out.println(AMARELO + "9  📐  Seno/Cosseno/Tangente" + RESET);
        System.out.println(AMARELO + "10 🎲  Gerar número aleatório" + RESET);
        System.out.println(VERMELHO + "11 ❌  Sair" + RESET);
    }
   
    private static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print(VERMELHO + "Entrada inválida. Digite um número: " + RESET);
            scanner.next(); // Descarta entrada inválida
        }
        return scanner.nextInt();
    }
   
    private static double lerDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print(VERMELHO + "Entrada inválida. Digite um número: " + RESET);
            scanner.next(); // Descarta entrada inválida
        }
        return scanner.nextDouble();
    }
   
    public static String calcular(int operacao, double num1, double num2) {
        try {
            switch (operacao) {
                case 1:  // Adição
                    return String.format("%.2f + %.2f = %.2f", num1, num2, num1 + num2);
                case 2:  // Subtração
                    return String.format("%.2f - %.2f = %.2f", num1, num2, num1 - num2);
                case 3:  // Multiplicação
                    return String.format("%.2f × %.2f = %.2f", num1, num2, num1 * num2);
                case 4:  // Divisão
                    if (num2 == 0) return VERMELHO + "Erro: Divisão por zero!" + RESET;
                    return String.format("%.2f ÷ %.2f = %.2f", num1, num2, num1 / num2);
                case 5:  // Potência
                    return String.format("%.2f ^ %.2f = %.2f", num1, num2, Math.pow(num1, num2));
                case 6:  // Raiz Quadrada
                    if (num1 < 0) return VERMELHO + "Erro: Raiz de número negativo!" + RESET;
                    return String.format("√%.2f = %.2f", num1, Math.sqrt(num1));
                case 7:  // Potência de 2
                    return String.format("%.2f² = %.2f", num1, Math.pow(num1, 2));
                case 8:  // Média
                    return String.format("Média(%.2f, %.2f) = %.2f", num1, num2, (num1 + num2) / 2);
                case 9:  // Funções trigonométricas
                    double radianos = Math.toRadians(num1);
                    return String.format("sen(%.2f°) = %.2f\ncos(%.2f°) = %.2f\ntan(%.2f°) = %.2f",
                                       num1, Math.sin(radianos),
                                       num1, Math.cos(radianos),
                                       num1, Math.tan(radianos));
                case 10: // Número aleatório
                    return String.format("Número aleatório: %.2f", Math.random());
                default:
                    return VERMELHO + "Operação inválida!" + RESET;
            }
        } catch (Exception e) {
            return VERMELHO + "Erro durante o cálculo: " + e.getMessage() + RESET;
        }
    }
}
