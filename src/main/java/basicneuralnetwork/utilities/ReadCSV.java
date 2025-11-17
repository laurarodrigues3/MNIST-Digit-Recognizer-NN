package basicneuralnetwork.utilities;

import java.io.*;
import java.util.ArrayList;

/**
 * Classe que permite a leitura de um ficheiro CSV e a sua conversão para um ArrayList de arrays de doubles.
 *
 * @author Laura Rodrigues 80232
 * @author Lucas Galheto 79884
 * @version 1.0 (07/12/2024)
 */

public class ReadCSV {

    /**
     * Lê um ficheiro CSV e converte cada uma das linhas para um array de doubles.
     *
     * @param fileCaminho caminho do arquivo CSV que vai ser lido.
     * @return ArrayList de arrays de doubles, onde cada array representa uma linha do arquivo CSV.
     * @throws IOException em caso de erro de leitura do ficheiro.
     */
    public static ArrayList<double[]> readCSV(String fileCaminho) {
        ArrayList<double[]> dataSet = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileCaminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] stringValores = linha.split(",");
                double[] doubleValores = new double[stringValores.length];
                for (int i = 0; i < stringValores.length; i++) {
                    doubleValores[i] = Double.parseDouble(stringValores[i]);
                }
                dataSet.add(doubleValores);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return dataSet;
    }
}
