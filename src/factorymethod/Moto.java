package factorymethod;

/**
 * Produto concreto: representa uma Moto.
 * Implementa a interface Veiculo definindo seu próprio comportamento
 * para exibirDetalhes().
 */
public class Moto implements Veiculo {

    @Override
    public void exibirDetalhes() {
        System.out.println("Veículo: Moto | 2 rodas, indicado para deslocamentos rápidos e econômicos.");
    }
}
