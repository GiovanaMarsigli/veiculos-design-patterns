package abstractfactory;

/** Produto concreto da família Volkswagen: Sedan. */
public class VolksVirtus implements Sedan {

    @Override
    public void exibirPortaMalas() {
        System.out.println("Volkswagen Virtus (Sedan) | Porta-malas: 521 litros.");
    }
}
