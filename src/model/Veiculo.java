package model;

import java.util.Locale;

/** Dados comuns a todos os veículos cadastrados no sistema. */
public abstract class Veiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private float velMax;
    private Motor motor;

    public Veiculo() {
        this("", "", "", 0, "", 0.0f, 0, 0.0f);
    }

    public Veiculo(String placa, String marca, String modelo, int ano,
                   String cor, float velMax, int potencia, float capCilindros) {
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setAno(ano);
        setCor(cor);
        setVelMax(velMax);
        this.motor = new Motor(potencia, capCilindros);
    }

    public void setPlaca(String placa) {
        this.placa = placa == null ? "" : placa.trim().toUpperCase(Locale.ROOT);
    }

    public void setMarca(String marca) {
        this.marca = marca == null ? "" : marca.trim();
    }

    public void setModelo(String modelo) {
        this.modelo = modelo == null ? "" : modelo.trim();
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setCor(String cor) {
        this.cor = cor == null ? "" : cor.trim();
    }

    public void setVelMax(float velMax) {
        this.velMax = velMax;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public String getCor() {
        return cor;
    }

    public float getVelMax() {
        return velMax;
    }

    public Motor getMotor() {
        return motor;
    }

    /** Retorna os dados comuns; subclasses acrescentam seus próprios atributos. */
    public String getInfoVeiculo() {
        String quebra = System.lineSeparator();
        return "Placa: " + placa + quebra
                + "Marca: " + marca + quebra
                + "Modelo: " + modelo + quebra
                + "Ano: " + ano + quebra
                + "Cor: " + cor + quebra
                + "Velocidade máxima: " + String.format(Locale.ROOT, "%.1f km/h", velMax) + quebra
                + "Motor: " + motor;
    }
}
