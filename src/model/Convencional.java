package model;

/** Veículo convencional, com capacidade informada em número de lugares. */
public class Convencional extends Veiculo {
    private int lugares;

    public Convencional() {
        this(0);
    }

    public Convencional(int lugares) {
        super();
        this.lugares = lugares;
    }

    public void setLugares(int lugares) {
        this.lugares = lugares;
    }

    public int getLugares() {
        return lugares;
    }

    @Override
    public String getInfoVeiculo() {
        return "Tipo: Convencional" + System.lineSeparator()
                + super.getInfoVeiculo() + System.lineSeparator()
                + "Lugares: " + lugares;
    }
}
