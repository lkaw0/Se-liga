package control;

import model.BaseDados;
import model.Carga;
import model.Convencional;
import model.Veiculo;
import view.Visao;

/** Ponto de entrada e coordenação das operações do sistema. */
public class Controle {
    private final BaseDados baseDados;

    public Controle() {
        baseDados = new BaseDados();
    }

    public static void main(String[] args) {
        new Controle().executar();
    }

    private void executar() {
        boolean continuar = true;
        Visao.escreverDados("=== Cadastro de veículos ===");
        while (continuar) {
            mostrarMenu();
            int opcao = lerInteiro("Escolha uma opção: ", 1, 5);
            switch (opcao) {
                case 1:
                    cadastrarConvencional();
                    break;
                case 2:
                    cadastrarCarga();
                    break;
                case 3:
                    listarVeiculos();
                    break;
                case 4:
                    consultarVeiculo();
                    break;
                case 5:
                    continuar = false;
                    Visao.escreverDados("Sistema encerrado.");
                    break;
                default:
                    // A faixa é validada antes do switch.
                    break;
            }
        }
    }

    private void mostrarMenu() {
        Visao.escreverDados("\n1 - Cadastrar veículo convencional"
                + "\n2 - Cadastrar veículo de carga"
                + "\n3 - Listar veículos"
                + "\n4 - Buscar pela placa"
                + "\n5 - Sair");
    }

    private void cadastrarConvencional() {
        Convencional veiculo = new Convencional();
        preencherDadosComuns(veiculo);
        veiculo.setLugares(lerInteiro("Quantidade de lugares: ", 1, Integer.MAX_VALUE));
        salvarVeiculo(veiculo);
    }

    private void cadastrarCarga() {
        Carga veiculo = new Carga();
        preencherDadosComuns(veiculo);
        veiculo.setCapMax(lerFloat("Capacidade máxima em kg: ", 0.01f));
        salvarVeiculo(veiculo);
    }

    private void preencherDadosComuns(Veiculo veiculo) {
        veiculo.setPlaca(lerTexto("Placa: "));
        veiculo.setMarca(lerTexto("Marca: "));
        veiculo.setModelo(lerTexto("Modelo: "));
        veiculo.setAno(lerInteiro("Ano: ", 1, Integer.MAX_VALUE));
        veiculo.setCor(lerTexto("Cor: "));
        veiculo.setVelMax(lerFloat("Velocidade máxima em km/h: ", 0.01f));
        veiculo.getMotor().setPotencia(lerInteiro("Potência do motor em cv: ", 1, Integer.MAX_VALUE));
        veiculo.getMotor().setCapCilindros(lerFloat("Cilindradas em litros: ", 0.01f));
    }

    private void salvarVeiculo(Veiculo veiculo) {
        try {
            if (veiculo instanceof Convencional) {
                baseDados.addVeiculoConvencional((Convencional) veiculo);
            } else {
                baseDados.addVeiculoCarga((Carga) veiculo);
            }
            Visao.escreverDados("Veículo " + veiculo.getPlaca() + " cadastrado com sucesso.");
        } catch (IllegalArgumentException e) {
            Visao.escreverDados("Não foi possível cadastrar: " + e.getMessage());
        }
    }

    private void listarVeiculos() {
        int total = baseDados.getNConvencionais() + baseDados.getNCargas();
        if (total == 0) {
            Visao.escreverDados("Ainda não há veículos cadastrados.");
            return;
        }

        Visao.escreverDados("\n--- Veículos convencionais (" + baseDados.getNConvencionais() + ") ---");
        for (int i = 0; i < baseDados.getNConvencionais(); i++) {
            Visao.escreverDados(baseDados.getVeiculoConvencional(i).getInfoVeiculo() + "\n");
        }
        Visao.escreverDados("--- Veículos de carga (" + baseDados.getNCargas() + ") ---");
        for (int i = 0; i < baseDados.getNCargas(); i++) {
            Visao.escreverDados(baseDados.getVeiculoCarga(i).getInfoVeiculo() + "\n");
        }
    }

    private void consultarVeiculo() {
        String placa = lerTexto("Placa para busca: ");
        Veiculo veiculo = baseDados.buscarVeiculo(placa);
        if (veiculo == null) {
            Visao.escreverDados("Nenhum veículo encontrado com a placa " + placa + ".");
        } else {
            Visao.escreverDados("\n" + veiculo.getInfoVeiculo());
        }
    }

    private String lerTexto(String mensagem) {
        while (true) {
            String valor = Visao.lerDados(mensagem).trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            Visao.escreverDados("Este campo é obrigatório.");
        }
    }

    private int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            String valor = Visao.lerDados(mensagem).trim();
            try {
                int numero = Integer.parseInt(valor);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // Informa a faixa abaixo e solicita a entrada novamente.
            }
            Visao.escreverDados("Digite um número inteiro entre " + minimo + " e " + maximo + ".");
        }
    }

    private float lerFloat(String mensagem, float minimo) {
        while (true) {
            String valor = Visao.lerDados(mensagem).trim().replace(',', '.');
            try {
                float numero = Float.parseFloat(valor);
                if (!Float.isNaN(numero) && !Float.isInfinite(numero) && numero >= minimo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // Informa a faixa abaixo e solicita a entrada novamente.
            }
            Visao.escreverDados("Digite um número válido maior ou igual a " + minimo + ".");
        }
    }
}
