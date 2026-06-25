public class Transacao {
    // Atributos (o que uma transação tem?)
    private String tipo;
    private double valor;

    // Construtor (como criamos uma nova transação?)
    public Transacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    // Método para transformar a transação em texto formatado
    public String formatar() {
        if (this.tipo.equals("Receita")) {
            return "🟢 Receita: +R$ " + this.valor;
        } else {
            return "🔴 Despesa: -R$ " + this.valor;
        }
    }
}
