package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Mantém os veículos convencionais e de carga em coleções separadas. */
public class BaseDados {
    private final ArrayList<Convencional> veiculosConv;
    private int nConvencionais;
    private final ArrayList<Carga> veiculosCargas;
    private int nCargas;

    public BaseDados() {
        veiculosConv = new ArrayList<Convencional>();
        veiculosCargas = new ArrayList<Carga>();
        nConvencionais = 0;
        nCargas = 0;
    }

    public int getNConvencionais() {
        return nConvencionais;
    }

    public int getNCargas() {
        return nCargas;
    }

    /** Retorna o item pelo índice iniciado em zero, ou null se o índice for inválido. */
    public Convencional getVeiculoConvencional(int i) {
        return itemOuNulo(veiculosConv, i);
    }

    /** Retorna o item pelo índice iniciado em zero, ou null se o índice for inválido. */
    public Carga getVeiculoCarga(int i) {
        return itemOuNulo(veiculosCargas, i);
    }

    public void addVeiculoConvencional(Convencional novo) {
        validarNovoVeiculo(novo);
        veiculosConv.add(novo);
        nConvencionais = veiculosConv.size();
    }

    public void addVeiculoCarga(Carga novo) {
        validarNovoVeiculo(novo);
        veiculosCargas.add(novo);
        nCargas = veiculosCargas.size();
    }

    /** Procura a placa sem diferenciar maiúsculas de minúsculas ou espaços externos. */
    public Veiculo buscarVeiculo(String placa) {
        String chave = normalizarPlaca(placa);
        if (chave.isEmpty()) {
            return null;
        }
        for (Convencional veiculo : veiculosConv) {
            if (normalizarPlaca(veiculo.getPlaca()).equals(chave)) {
                return veiculo;
            }
        }
        for (Carga veiculo : veiculosCargas) {
            if (normalizarPlaca(veiculo.getPlaca()).equals(chave)) {
                return veiculo;
            }
        }
        return null;
    }

    private void validarNovoVeiculo(Veiculo novo) {
        if (novo == null) {
            throw new IllegalArgumentException("O veículo não pode ser nulo.");
        }
        String placa = normalizarPlaca(novo.getPlaca());
        if (placa.isEmpty()) {
            throw new IllegalArgumentException("A placa do veículo deve ser informada.");
        }
        if (buscarVeiculo(placa) != null) {
            throw new IllegalArgumentException("Já existe um veículo cadastrado com essa placa.");
        }
    }

    private static String normalizarPlaca(String placa) {
        return placa == null ? "" : placa.trim().toUpperCase(Locale.ROOT);
    }

    private static <T> T itemOuNulo(List<T> itens, int indice) {
        return indice < 0 || indice >= itens.size() ? null : itens.get(indice);
    }
}
