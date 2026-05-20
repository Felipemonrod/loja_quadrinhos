package model;

public enum NivelAssinatura {
    BRONZE("Bronze", 3),
    PRATA("Prata", 5),
    OURO("Ouro", 7),
    PLATINA("Platina", 10);

    private final String nome;
    private final int limiteItens;

    NivelAssinatura(String nome, int limiteItens) {
        this.nome = nome;
        this.limiteItens = limiteItens;
    }

    public String getNome() {
        return nome;
    }

    public int getLimiteItens() {
        return limiteItens;
    }
}
