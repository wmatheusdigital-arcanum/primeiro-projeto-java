import javax.swing.JOptionPane; // 🌟 NOVO: Ferramenta para criar janelas visuais
import java.util.ArrayList;

public class PrincipalVisual {
    public static void main(String[] args) {
        double saldo = 0.0;
        int opcao = 0;
        
        // Agora nossa lista guarda objetos do tipo 'Transacao' que criamos antes!
        ArrayList<Transacao> historico = new ArrayList<>();

        JOptionPane.showMessageDialog(null, "Bem-vindo ao seu Gerenciador Financeiro Visual!", "Finanças v1.0", JOptionPane.INFORMATION_MESSAGE);

        while (opcao != 5) {
            // Criando o texto do menu
            String menu = "--- MENU PRINCIPAL ---\n"
                        + "1. Verificar Saldo\n"
                        + "2. Depositar (Receita)\n"
                        + "3. Sacar (Despesa)\n"
                        + "4. Ver Extrato\n"
                        + "5. Sair do Sistema\n\n"
                        + "Escolha uma opção:";

            // Mostra a janela de entrada e lê o que foi digitado
            String entrada = JOptionPane.showInputDialog(null, menu, "Menu", JOptionPane.QUESTION_MESSAGE);
            
            // Se o usuário clicar em "Cancelar" ou fechar a janela, o programa fecha com segurança
            if (entrada == null) {
                break;
            }

            // Converte o texto digitado em um número inteiro
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    JOptionPane.showMessageDialog(null, "💵 Seu saldo atual é: R$ " + saldo, "Saldo", JOptionPane.INFORMATION_MESSAGE);
                    break;
                
                case 2:
                    String valorDepStr = JOptionPane.showInputDialog(null, "Digite o valor da receita (R$):", "Depositar", JOptionPane.PLAIN_MESSAGE);
                    if (valorDepStr != null) {
                        double valorDeposito = Double.parseDouble(valorDepStr);
                        saldo += valorDeposito;
                        
                        // Criamos o objeto Transacao e guardamos na lista
                        historico.add(new Transacao("Receita", valorDeposito));
                        
                        JOptionPane.showMessageDialog(null, "✅ Receita adicionada com sucesso!");
                    }
                    break;
                
                case 3:
                    String valorSaqStr = JOptionPane.showInputDialog(null, "Digite o valor da despesa (R$):", "Sacar", JOptionPane.PLAIN_MESSAGE);
                    if (valorSaqStr != null) {
                        double valorSaque = Double.parseDouble(valorSaqStr);
                        saldo -= valorSaque;
                        
                        // Criamos o objeto Transacao e guardamos na lista
                        historico.add(new Transacao("Despesa", valorSaque));
                        
                        JOptionPane.showMessageDialog(null, "❌ Despesa registrada!");
                    }
                    break;
                
                case 4:
                    String extratoTexto = "";
                    if (historico.isEmpty()) {
                        extratoTexto = "Nenhuma movimentação realizada ainda.";
                    } else {
                        for (Transacao t : historico) {
                            extratoTexto += t.formatar() + "\n"; // Usa o método do nosso objeto!
                        }
                    }
                    JOptionPane.showMessageDialog(null, extratoTexto, "📜 Extrato da Conta", JOptionPane.INFORMATION_MESSAGE);
                    break;
                
                case 5:
                    JOptionPane.showMessageDialog(null, "👋 Obrigado por usar o sistema! Até logo.");
                    break;
                
                default:
                    JOptionPane.showMessageDialog(null, "⚠️ Opção inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
                    break;
            }
        }
    }
}
