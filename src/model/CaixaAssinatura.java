package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Composite: agrupa itens e delega operações recursivamente
public class CaixaAssinatura implements ItemCaixa {

    private final NivelAssinatura nivel;
    private final List<ItemCaixa> itens = new ArrayList<>();

    public CaixaAssinatura(NivelAssinatura nivel) {
        this.nivel = nivel;
        preencherAleatoriamente();
    }

    private void preencherAleatoriamente() {
        TipoItem[] tipos = TipoItem.values();
        Random random = new Random();

        for (int i = 0; i < nivel.getLimiteItens(); i++) {
            TipoItem tipoSorteado = tipos[random.nextInt(tipos.length)];
            itens.add(new Item(tipoSorteado));
        }
    }

    public void adicionarItem(ItemCaixa item) {
        if (itens.size() < nivel.getLimiteItens()) {
            itens.add(item);
        } else {
            System.out.println("Caixa cheia! Limite de " + nivel.getLimiteItens() + " itens atingido.");
        }
    }

    public void removerItem(ItemCaixa item) {
        itens.remove(item);
    }

    @Override
    public void exibir(String indent) {
        System.out.println(indent + "+--------------------------------------+");
        System.out.printf("%s|  Caixa %-30s|%n", indent, nivel.getNome());
        System.out.printf("%s|  %d item(s) incluido(s)                 |%n", indent, itens.size());
        System.out.println(indent + "+--------------------------------------+");

        for (ItemCaixa item : itens) {
            item.exibir(indent + "  ");
        }

        System.out.printf("%s  ----------------------------------%n", indent);
        System.out.printf("%s  Valor Total:       R$ %6.2f%n", indent, getValor());
    }

    @Override
    public double getValor() {
        return itens.stream().mapToDouble(ItemCaixa::getValor).sum();
    }

    public NivelAssinatura getNivel() {
        return nivel;
    }

    public List<ItemCaixa> getItens() {
        return itens;
    }
}
