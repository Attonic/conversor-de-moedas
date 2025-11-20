import java.util.Scanner;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConverterMoeda servico = new ConverterMoeda();

        System.out.println("Carregando taxas atuais...");

        Moeda dadosMoeda = servico.buscarTaxas();
        Map<String, Double> taxas = dadosMoeda.conversion_rates();

        String menu = """
                ************************************************
                |      CONVERSOR DE MOEDAS - CHALLENGE       |
                ************************************************
                1) Dólar (USD)  ==> Peso Argentino (ARS)
                2) Peso Argentino (ARS) ==> Dólar (USD)
                3) Dólar (USD)  ==> Real Brasileiro (BRL)
                4) Real Brasileiro (BRL) ==> Dólar (USD)
                5) Dólar (USD)  ==> Peso Colombiano (COP)
                6) Peso Colombiano (COP) ==> Dólar (USD)
                
                7) Sair
                ************************************************
                Escolha uma opção válida:
                """;

        int opcao = 0;

        while (opcao != 7) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 7) break;

            String codigoOrigem = "";
            String codigoDestino = "";

            switch (opcao) {
                case 1 -> { codigoOrigem = "USD"; codigoDestino = "ARS"; }
                case 2 -> { codigoOrigem = "ARS"; codigoDestino = "USD"; }
                case 3 -> { codigoOrigem = "USD"; codigoDestino = "BRL"; }
                case 4 -> { codigoOrigem = "BRL"; codigoDestino = "USD"; }
                case 5 -> { codigoOrigem = "USD"; codigoDestino = "COP"; }
                case 6 -> { codigoOrigem = "COP"; codigoDestino = "USD"; }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            System.out.println("Digite o valor que deseja converter:");
            double valorInserido = leitura.nextDouble();


            double taxaOrigem = taxas.get(codigoOrigem);
            double taxaDestino = taxas.get(codigoDestino);

            double valorConvertido = (valorInserido / taxaOrigem) * taxaDestino;

            System.out.printf("Valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                    valorInserido, codigoOrigem, valorConvertido, codigoDestino);
        }
    }
}