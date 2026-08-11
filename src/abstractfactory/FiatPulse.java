package abstractfactory;

/**
 * Produto concreto da família Fiat: SUV.
 * Adicionado na Parte 3 para atender à nova exigência de mercado.
 */
public class FiatPulse implements SUV {

    @Override
    public void exibirAltura() {
        System.out.println("Fiat Pulse (SUV) | Altura do veículo: 1,55 m.");
    }
}
