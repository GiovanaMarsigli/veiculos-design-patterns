package factorymethod;

/**
 * Implementação do padrão Factory Method.
 * Centraliza a lógica de criação dos veículos, para que o cliente
 * (a classe Main / a interface gráfica) nunca precise usar "new Carro()"
 * ou "new Moto()" diretamente.
 */
public class VeiculoFactory {

    /**
     * Cria um Veiculo de acordo com o tipo informado.
     *
     * @param tipo "CARRO" ou "MOTO" (não sensível a maiúsculas/minúsculas)
     * @return uma instância concreta de Veiculo
     * @throws IllegalArgumentException se o tipo não for reconhecido
     */
    public Veiculo criarVeiculo(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de veículo não pode ser nulo.");
        }

        switch (tipo.trim().toUpperCase()) {
            case "CARRO":
                return new Carro();
            case "MOTO":
                return new Moto();
            default:
                throw new IllegalArgumentException("Tipo de veículo desconhecido: " + tipo);
        }
    }
}
