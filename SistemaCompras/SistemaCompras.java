import java.util.ArrayList;
import java.util.List;

public class SistemaCompras {

    // Interface
    public interface Produto {
        String getNome();
        double getPreco();
    }

    // Implementações
    public static class Bebida implements Produto {
        private String nome;
        private double preco;
        private boolean alcoolica;

        public Bebida(String nome, double preco, boolean alcoolica) {
            this.nome = nome;
            this.preco = preco;
            this.alcoolica = alcoolica;
        }

        @Override
        public String getNome() {
            return nome;
        }

        @Override
        public double getPreco() {
            return preco;
        }

        @Override
        public String toString() {
            String tipo = alcoolica ? "Alcoólica" : "Não Alcoólica";
            return String.format("%s (Bebida - %s) - R$ %.2f", nome, tipo, preco);
        }
    }

    public static class Lanche implements Produto {
        private String nome;
        private double preco;
        private boolean salgado;

        public Lanche(String nome, double preco, boolean salgado) {
            this.nome = nome;
            this.preco = preco;
            this.salgado = salgado;
        }

        @Override
        public String getNome() {
            return nome;
        }

        @Override
        public double getPreco() {
            return preco;
        }

        @Override
        public String toString() {
            String sabor = salgado ? "Salgado" : "Doce";
            return String.format("%s (Lanche - %s) - R$ %.2f", nome, sabor, preco);
        }
    }

    public static class Higiene implements Produto {
        private String nome;
        private double preco;
        private String tipo;

        public Higiene(String nome, double preco, String tipo) {
            this.nome = nome;
            this.preco = preco;
            this.tipo = tipo.equalsIgnoreCase("líquido") ? "Líquido" : "Sólido";
        }

        @Override
        public String getNome() {
            return nome;
        }

        @Override
        public double getPreco() {
            return preco;
        }

        @Override
        public String toString() {
            return String.format("%s (Higiene - %s) - R$ %.2f", nome, tipo, preco);
        }
    }

    // Classe Carrinho
    public static class Carrinho {
        private List<Produto> itens;
        private static final double DESCONTO_PERCENTUAL = 0.10;
        private static final double VALOR_MINIMO_DESCONTO = 100.00;

        public Carrinho() {
            this.itens = new ArrayList<>();
        }

        public void adicionarProduto(Produto p) {
            this.itens.add(p);
            System.out.println("-> Adicionado: " + p.getNome());
        }

        public double calcularTotal() {
            double total = 0.0;
            for (Produto produto : itens) {
                total += produto.getPreco();
            }
            return total;
        }

        public double aplicarDesconto() {
            double total = calcularTotal();
            if (total > VALOR_MINIMO_DESCONTO) {
                double desconto = total * DESCONTO_PERCENTUAL;
                return total - desconto;
            }
            return total;
        }

        public void listarProdutos() {
            if (itens.isEmpty()) {
                System.out.println("O carrinho está vazio.");
                return;
            }
            
            System.out.println("\n===== ITENS NO CARRINHO =====");
            for (Produto produto : itens) {
                System.out.println(produto);
            }
            System.out.println("=============================");
        }
    }

    // Classe Main
    public static void main(String[] args) {
        // 1. Instanciar Produtos
        Produto refri = new Bebida("Coca-Cola", 5.50, false);
        Produto salgado = new Lanche("Doritos", 4.90, true);
        Produto shampoo = new Higiene("Shampoo Clear Men", 25.00, "Líquido");
        Produto skol = new Bebida("Skol Beats", 6.00, true); 

        // 2. Adicionar itens ao carrinho
        Carrinho meuCarrinho = new Carrinho();
        
        meuCarrinho.adicionarProduto(refri);
        meuCarrinho.adicionarProduto(salgado);
        meuCarrinho.adicionarProduto(shampoo);
        meuCarrinho.adicionarProduto(skol);

        meuCarrinho.listarProdutos();

        double totalBruto = meuCarrinho.calcularTotal();
        double totalComDesconto = meuCarrinho.aplicarDesconto();
        
        System.out.printf("\nVALOR TOTAL BRUTO: R$ %.2f\n", totalBruto);
        
        if (totalBruto > Carrinho.VALOR_MINIMO_DESCONTO) {
            double descontoAplicado = totalBruto - totalComDesconto;
            System.out.printf("DESCONTO (10%%): -R$ %.2f\n", descontoAplicado);
            System.out.printf("VALOR TOTAL A PAGAR (C/ DESCONTO): R$ %.2f\n", totalComDesconto);
        } else {
            System.out.println("Nenhum desconto aplicado.");
        }
    }
}