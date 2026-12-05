package model;

/** Representa o motor instalado em um veículo. */
public class Motor {
    private int potencia;
    private float capCilindros;

    public Motor() {
        this(0, 0.0f);
    }

    public Motor(int potencia, float capCi) {
        this.potencia = potencia;
        this.capCilindros = capCi;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void setCapCilindros(float capCilindros) {
        this.capCilindros = capCilindros;
    }

    public int getPotencia() {
        return potencia;
    }

    public float getCapCilindros() {
        return capCilindros;
    }

    @Override
    public String toString() {
        return "Potência: " + potencia + " cv | Cilindradas: " + capCilindros + " L";
    }
}
