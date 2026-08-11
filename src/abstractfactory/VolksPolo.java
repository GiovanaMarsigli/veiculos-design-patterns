package abstractfactory;

/** Produto concreto da família Volkswagen: Hatch. */
public class VolksPolo implements Hatch {

    @Override
    public void exibirConsumo() {
        System.out.println("Volkswagen Polo (Hatch) | Consumo médio: 14 km/l na cidade.");
    }
}
