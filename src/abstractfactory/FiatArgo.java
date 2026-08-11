package abstractfactory;

/** Produto concreto da família Fiat: Hatch. */
public class FiatArgo implements Hatch {

    @Override
    public void exibirConsumo() {
        System.out.println("Fiat Argo (Hatch) | Consumo médio: 13 km/l na cidade.");
    }
}
