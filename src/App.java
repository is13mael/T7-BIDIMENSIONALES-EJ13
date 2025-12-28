public class App {
    public static void main(String[] args) throws Exception {
        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        final int NumPaises = 4;
        final int NumPersonas = 10;

        int[][] estaturas = new int[NumPaises][NumPersonas];

        //Generamos estaturas aleatorias
        for(int i = 0; i < NumPaises; i++){
            for(int j = 0; j < NumPersonas; j++){
                estaturas[i][j] = (int)(Math.random()*211);
            }
        }

        System.out.printf("%52s", "");
        System.out.print("MED MIN MAX");
        System.out.println();

        //Procesar y mostrar datos de cada país
        for(int i = 0; i < NumPaises; i++){
            //Ver nombre ddel país
            System.out.printf("%-10s", pais[i]);

            //Calcular máx, min y suma
            int maximo = estaturas[i][0];
            int minimo = estaturas[i][0];
            int suma = 0;

            //Mostrar estaturas individuales
            for(int j = 0; j < NumPersonas; j++){
                System.out.printf("%4d", estaturas[i][j]);
                if (estaturas[i][j] > maximo) {
                    maximo = estaturas[i][j];
                }

                if (estaturas[i][j] < minimo) {
                    minimo = estaturas[i][j];
                }
                suma += estaturas[i][j];
            }

            //Media sin decimales
            int media = suma /NumPersonas;

            System.out.printf("| %3d %3d %3d", media, minimo, maximo);
            System.out.println();
        }
    }
}
