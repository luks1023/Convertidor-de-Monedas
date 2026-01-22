import java.util.Scanner;

public class ConversorMoneda {



        public static void Convertidor(
                String monedaBase,
                String monedaTarget,
                ConsultaMoneda consulta,
                Scanner lectura
        ) {

            Monedas monedas = consulta.buscarMoneda(monedaBase, monedaTarget);

            if (!"success".equals(monedas.result())) {
                System.out.println("Error al consultar la API");
                return;
            }

            Double tasa = monedas.conversion_rates().get(monedaTarget);

            if (tasa == null) {
                System.out.println("No se encontró la moneda destino");
                return;
            }

            System.out.println("----------------------------------");

            if (tasa < 1) {
                double tasaInvertida = 1 / tasa;
                System.out.printf(
                        "%.0f %s = 1 %s%n",
                        tasaInvertida, monedaBase, monedaTarget
                );
            } else {
                System.out.printf(
                        "1 %s = %.2f %s%n",
                        monedaBase, tasa, monedaTarget
                );
            }

            System.out.println("----------------------------------");

            System.out.print("Ingrese el valor a convertir: ");
            double valor = lectura.nextDouble();
            lectura.nextLine();

            double resultado = valor * tasa;

            System.out.println("----------------------------------");
            System.out.printf("Resultado: %.2f %s = %.2f %s%n",
                    valor, monedaBase, resultado, monedaTarget);
            System.out.println("----------------------------------");
        }
    }
