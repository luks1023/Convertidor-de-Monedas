import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();

        int opcion = 0;
        while (opcion != 9) {
            System.out.println("""
                                        -----------------------------------------
                                        Bienvenidos a su convertidor de monedas
                    
                                        1. Dolar --> Peso Argentino
                                        2. Peso Argentino --> Dolar
                                        3. Dolar --> Real Brasilero
                                        4. Real Brasilero --> Dolar  
                                        5. Dolar --> Peso Colombiano
                                        6. Peso Colombiano --> Dolar
                                        7. Peso Colombiano --> Dolar Canadiense
                                        8. Dolar Canadiense --> Peso Colombiano
                                        9. Salir
                    
                                        Elija Su opción:
                                        -----------------------------------------
                    
                    
                    """);
            opcion = lectura.nextInt();
            lectura.nextLine();


            switch (opcion){
                case 1:
                    ConversorMoneda.Convertidor("USD", "ARS" , consulta,lectura);
                    break;

                case 2:
                    ConversorMoneda.Convertidor("ARS", "USD" , consulta,lectura);
                    break;


                case 3:
                    ConversorMoneda.Convertidor("USD", "BRL" , consulta,lectura);
                    break;


                case 4:
                    ConversorMoneda.Convertidor("BRL", "USD" , consulta,lectura);
                    break;


                case 5:
                    ConversorMoneda.Convertidor("USD", "COP" , consulta,lectura);
                    break;


                case 6:
                    ConversorMoneda.Convertidor("COP", "USD" , consulta,lectura);
                    break;

                case 7:
                    ConversorMoneda.Convertidor("COP", "CAD" , consulta,lectura);
                    break;

                case 8:
                    ConversorMoneda.Convertidor("CAD", "COP" , consulta,lectura);
                    break;

                case 9:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no válida");
                    break;


            }

        }

    }
}

