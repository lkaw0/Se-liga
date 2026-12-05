package model;

/** Veículo destinado ao transporte de carga. */
public class Carga extends Veiculo {
    private float capMax;

    public Carga() {
        this(0.0f);
    }

    public Carga(float capMax) {
        super();
        this.capMax = capMax;
    }

    public void setCapMax(float capMax) {
        this.capMax = capMax;
    }

    public float getCapMax() {
        return capMax;
    }

    @Override
    public String getInfoVeiculo() {
        return "Tipo: Carga" + System.lineSeparator()
                + super.getInfoVeiculo() + System.lineSeparator()
                + "Capacidade máxima: " + capMax + " kg";
    }
}
