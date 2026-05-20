import model.CaixaAssinatura;
import model.NivelAssinatura;

public class App {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   LOJA DE QUADRINHOS - Caixa Assinatura  ");
        System.out.println("===========================================\n");

        for (NivelAssinatura nivel : NivelAssinatura.values()) {
            CaixaAssinatura caixa = new CaixaAssinatura(nivel);
            caixa.exibir("");
            System.out.println();
        }
    }
}
