package abstractfactory;

/**
 * Produto concreto da família Volkswagen: SUV.
 * Adicionado na Parte 3 para atender à nova exigência de mercado.
 */
public class VolksTCross implements SUV {

    @Override
    public void exibirAltura() {
        System.out.println("Volkswagen T-Cross (SUV) | Altura do veículo: 1,58 m.");
    }
}
