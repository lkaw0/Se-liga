# Sistema de cadastro de veículos

Aplicação de console em Java baseada no diagrama de classes fornecido. O código está organizado nos pacotes `model`, `control` e `view`.

## Executar

Com o JDK instalado, abra o terminal nesta pasta e compile os arquivos:

```text
javac -encoding UTF-8 -d bin src/model/Motor.java src/model/Veiculo.java src/model/Convencional.java src/model/Carga.java src/model/BaseDados.java src/view/Visao.java src/control/Controle.java
java -cp bin control.Controle
```

O menu permite cadastrar veículos convencionais e de carga, listar os registros e pesquisar pela placa. A placa é armazenada em maiúsculas e não pode se repetir.
