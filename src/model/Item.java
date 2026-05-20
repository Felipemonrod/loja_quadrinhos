package model;

// Leaf: elemento simples da composição, sem filhos
public class Item implements ItemCaixa {

    private final TipoItem tipo;

    public Item(TipoItem tipo) {
        this.tipo = tipo;
    }

    @Override
    public void exibir(String indent) {
        System.out.printf("%s- %-12s R$ %5.2f%n", indent, tipo.getNome(), tipo.getPreco());
    }

    @Override
    public double getValor() {
        return tipo.getPreco();
    }

    public TipoItem getTipo() {
        return tipo;
    }
}
