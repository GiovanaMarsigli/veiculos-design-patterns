package abstractfactory;

/** Fábrica concreta: produz toda a família de veículos da Fiat. */
public class FiatFactory implements MontadoraFactory {

    @Override
    public Sedan criarSedan() {
        return new FiatCronos();
    }

    @Override
    public Hatch criarHatch() {
        return new FiatArgo();
    }

    @Override
    public SUV criarSUV() {
        return new FiatPulse();
    }
}
