import basicneuralnetwork.NeuralNetwork;
import basicneuralnetwork.utilities.FileReaderAndWriter;

import java.util.Scanner;

/**
 * Classe Main que permite utilizar a rede neuronal artificial treinada.
 *
 * @author Laura Rodrigues 
 * @version 1.0 (07/12/2024)
 */
public class Main {

    /**
     * Método principal que faz uso da rede neuronal treinada.
     * @param args
     */
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        String input = s.nextLine();

        String[] valoresInput = input.split(",");

        double[] datasetNormalizado = new double[valoresInput.length];

        for (int i = 0; i < valoresInput.length; i++) {
            double valor = Double.parseDouble(valoresInput[i]);
            if(valor < 0.0){
                datasetNormalizado[i] = 0.0;
            }
            else if(valor > 1.0){
                datasetNormalizado[i] = 1.0;
            }
            else{
                datasetNormalizado[i] = valor;
            }
        }

        s.close();

        FileReaderAndWriter frw = new FileReaderAndWriter();

        NeuralNetwork redeNeuronal = frw.readFromFile("src/main/resources/models/trainedNeuralNetwork.json");

        double[] label = redeNeuronal.guess(datasetNormalizado);

        if(label[0] >= 0.5){
            System.out.println(1);
        }
        else {
            System.out.println(0);
        }

    }

}
