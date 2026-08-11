package factorymethod;

/**
 * Produto concreto: representa um Carro.
 * Implementa a interface Veiculo definindo seu próprio comportamento
 * para exibirDetalhes().
 */
public class Carro implements Veiculo {

    @Override
    public void exibirDetalhes() {
        System.out.println("Veículo: Carro | 4 rodas, indicado para transporte de passageiros e carga leve.");
    }
}
