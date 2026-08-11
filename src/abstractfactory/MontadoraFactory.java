package abstractfactory;

/**
 * Fábrica Abstrata (Abstract Factory).
 * Define os métodos de criação de toda a família de produtos que uma
 * montadora deve ser capaz de fabricar.
 *
 * OBS (Parte 3): o método criarSUV() foi adicionado depois que o mercado
 * passou a exigir esse novo tipo de carro. Essa alteração é exatamente
 * a limitação clássica do Abstract Factory: como a "família de produtos"
 * é fixada na interface, adicionar um novo tipo de produto obriga a
 * alterar a interface MontadoraFactory e TODAS as suas implementações
 * concretas (FiatFactory e VolksFactory), quebrando o princípio
 * Aberto/Fechado (OCP). Mais detalhes no README.
 */
public interface MontadoraFactory {
    Sedan criarSedan();
    Hatch criarHatch();
    SUV criarSUV();
}
