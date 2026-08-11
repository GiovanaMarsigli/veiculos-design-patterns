# Design Patterns em Java — Factory Method & Abstract Factory

Atividade em dupla — **Giovana Marsigli** e **Mariana Akemi**

Projeto em **Java + Swing** implementando os padrões de criação **Factory Method** e **Abstract Factory**, aplicados a um domínio de veículos.

## Estrutura do projeto

```
src/
 ├── factorymethod/       (Parte 1)
 │    ├── Veiculo.java          -> interface (Produto)
 │    ├── Carro.java            -> produto concreto
 │    ├── Moto.java             -> produto concreto
 │    ├── VeiculoFactory.java   -> Factory Method
 │    └── Main.java             -> cliente (Swing)
 │
 └── abstractfactory/      (Partes 2 e 3)
      ├── Sedan.java            -> produto abstrato
      ├── Hatch.java            -> produto abstrato
      ├── SUV.java              -> produto abstrato (adicionado na Parte 3)
      ├── FiatCronos.java       -> Sedan da família Fiat
      ├── FiatArgo.java         -> Hatch da família Fiat
      ├── FiatPulse.java        -> SUV da família Fiat (Parte 3)
      ├── VolksVirtus.java      -> Sedan da família Volkswagen
      ├── VolksPolo.java        -> Hatch da família Volkswagen
      ├── VolksTCross.java      -> SUV da família Volkswagen (Parte 3)
      ├── MontadoraFactory.java -> Abstract Factory
      ├── FiatFactory.java      -> fábrica concreta
      ├── VolksFactory.java     -> fábrica concreta
      └── Main.java             -> cliente (Swing)
```

## Como executar

```bash
# Factory Method
javac -d bin src/factorymethod/*.java
java -cp bin factorymethod.Main

# Abstract Factory
javac -d bin src/abstractfactory/*.java
java -cp bin abstractfactory.Main
```

Cada `Main` abre uma janela Swing com botões para acionar as fábricas — nenhuma classe cliente usa `new` sobre os produtos concretos (`Carro`, `Moto`, `FiatCronos`, `VolksPolo` etc.), apenas sobre as fábricas.

---

## Parte 1 — Factory Method

```mermaid
classDiagram
    class Veiculo {
        <<interface>>
        +exibirDetalhes() void
    }
    class Carro {
        +exibirDetalhes() void
    }
    class Moto {
        +exibirDetalhes() void
    }
    class VeiculoFactory {
        +criarVeiculo(tipo: String) Veiculo
    }
    class Main {
        -factory: VeiculoFactory
    }

    Veiculo <|.. Carro
    Veiculo <|.. Moto
    VeiculoFactory ..> Veiculo : cria
    VeiculoFactory ..> Carro : instancia
    VeiculoFactory ..> Moto : instancia
    Main --> VeiculoFactory : usa
```

---

## Partes 2 e 3 — Abstract Factory

```mermaid
classDiagram
    class Sedan {
        <<interface>>
        +exibirPortaMalas() void
    }
    class Hatch {
        <<interface>>
        +exibirConsumo() void
    }
    class SUV {
        <<interface>>
        +exibirAltura() void
    }

    class MontadoraFactory {
        <<interface>>
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }

    class FiatFactory {
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }
    class VolksFactory {
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }

    class FiatCronos
    class FiatArgo
    class FiatPulse
    class VolksVirtus
    class VolksPolo
    class VolksTCross

    MontadoraFactory <|.. FiatFactory
    MontadoraFactory <|.. VolksFactory

    Sedan <|.. FiatCronos
    Hatch <|.. FiatArgo
    SUV <|.. FiatPulse

    Sedan <|.. VolksVirtus
    Hatch <|.. VolksPolo
    SUV <|.. VolksTCross

    FiatFactory ..> FiatCronos : cria
    FiatFactory ..> FiatArgo : cria
    FiatFactory ..> FiatPulse : cria

    VolksFactory ..> VolksVirtus : cria
    VolksFactory ..> VolksPolo : cria
    VolksFactory ..> VolksTCross : cria

    class Main {
        -fabrica: MontadoraFactory
    }
    Main --> MontadoraFactory : usa
```

---

## Parte 3 — Reflexão sobre o desafio do SUV

Quando o mercado passou a exigir que **todas** as montadoras fabricassem também um SUV, foi necessário:

1. Criar a nova interface `SUV`.
2. Criar os novos produtos concretos `FiatPulse` e `VolksTCross`.
3. **Alterar a interface `MontadoraFactory`**, adicionando o método `criarSUV()`.
4. Como consequência do passo 3, **todas as fábricas concretas já existentes** (`FiatFactory` e `VolksFactory`) tiveram que ser alteradas para implementar o novo método.

Isso evidencia a principal limitação do padrão **Abstract Factory**: ele facilita adicionar uma **nova família** de produtos (por exemplo, uma nova montadora, como `ToyotaFactory`), bastando criar uma nova classe que implementa `MontadoraFactory` — sem alterar nada do que já existe.

Porém, adicionar um **novo tipo de produto** à família (como o SUV) exige alterar a interface `MontadoraFactory` e **todas** as suas implementações concretas, o que fere o **Princípio Aberto/Fechado (OCP)** do SOLID. Esse é um trade-off conhecido do padrão: ele otimiza a extensibilidade por *família de produtos*, não por *tipo de produto*.

---

## Requisitos atendidos

- [x] Interface `Veiculo` + produtos concretos `Carro` e `Moto` (Parte 1)
- [x] `VeiculoFactory` com `criarVeiculo(String tipo)` — sem `new` no cliente
- [x] Interface gráfica em Java Swing testando a fábrica
- [x] Interfaces `Sedan` e `Hatch` (Parte 2)
- [x] Famílias Fiat (`FiatCronos`, `FiatArgo`) e Volkswagen (`VolksVirtus`, `VolksPolo`)
- [x] `MontadoraFactory` (Abstract Factory) com `criarSedan()` e `criarHatch()`
- [x] `FiatFactory` e `VolksFactory`
- [x] Interface `SUV` integrada às duas famílias (`FiatPulse`, `VolksTCross`) (Parte 3)
- [x] Diagrama de classes (UML) publicado neste README
- [x] Código organizado e comentado nos pacotes `factorymethod` e `abstractfactory`

## Dupla

- Giovana Marsigli
- Mariana Akemi
