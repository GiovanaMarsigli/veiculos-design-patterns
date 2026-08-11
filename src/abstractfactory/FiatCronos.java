package abstractfactory;

/** Produto concreto da família Fiat: Sedan. */
public class FiatCronos implements Sedan {

    @Override
    public void exibirPortaMalas() {
        System.out.println("Fiat Cronos (Sedan) | Porta-malas: 525 litros.");
    }
}
