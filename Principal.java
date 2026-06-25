import java.util.ArrayList; // 🌟 NOVO: Importamos a ferramenta de listas
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double saldo = 0.0;
        int opcao = 0;

        // 🌟 NOVO: Criamos a nossa lista que vai guardar o histórico (extrato)
        ArrayList<String> historico = new ArrayList<>();

        System.out.println("=====================================");
        System.out.println("     SISTEMA FINANCEIRO COMPACTO     ");
        System.out.println("=====================================");

        // Agora a opção de sair mudou para 5, pois adicionamos o extrato como opção 4
        while (opcao != 5) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Verificar Saldo");
            System.out.println("2. Depositar (Receita)");
            System.out.println("3. Sacar (Despesa)");
            System.out.println("4. Ver Extrato"); // 🌟 NOVO
            System.out.println("5. Sair do Sistema");
            System.out.print("Escolha uma opção: ");
            
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n💵 Seu saldo atual é: R$ " + saldo);
                    break;
                
                case 2:
                    System.out.print("\nDigite o valor da receita: R$ ");
                    double valorDeposito = teclado.nextDouble();
                    saldo = saldo + valorDeposito;
                    
                    // 🌟 NOVO: Guarda o texto no histórico
                    historico.add("🟢 Receita: +R$ " + valorDeposito);
                    
                    System.out.println("✅ Receita adicionada com sucesso!");
                    break;
                
                case 3:
                    System.out.print("\nDigite o valor da despesa: R$ ");
                    double valorSaque = teclado.nextDouble();
                    saldo = saldo - valorSaque;
                    
                    // 🌟 NOVO: Guarda o texto no histórico
                    historico.add("🔴 Despesa: -R$ " + valorSaque);
                    
                    System.out.println("❌ Despesa registrada!");
                    break;
                
                case 4:
                    // 🌟 NOVO: Caso do Extrato
                    System.out.println("\n📜 --- EXTRATO DA CONTA ---");
                    if (historico.isEmpty()) {
                        System.out.println("Nenhuma movimentação realizada ainda.");
                    } else {
                        // Esse 'for' passa por cada item da nossa lista e imprime na tela
                        for (String movimentacao : historico) {
                            System.out.println(movimentacao);
                        }
                    }
                    System.out.println("---------------------------");
                    break;
                
                case 5:
                    System.out.println("\n👋 Obrigado por usar o sistema! Até logo.");
                    break;
                
                default:
                    System.out.println("\n⚠️ Opção inválida! Tente novamente.");
                    break;
            }
        }

        teclado.close();
    }
}