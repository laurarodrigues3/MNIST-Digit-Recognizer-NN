import basicneuralnetwork.NeuralNetwork;
import basicneuralnetwork.utilities.ReadCSV;
import basicneuralnetwork.utilities.FileReaderAndWriter;

import java.util.ArrayList;

/**
 * Classe Main de Treino que permite demonstrar a utilização da rede neuronal artificial para treino.
 *
 * @author Laura Rodrigues
 * @version 1.0 (07/12/2024)
 */
public class MainTreino {

    /**
     * Método principal que executa o treino da rede neuronal artificial.
     * @param args
     */
    public static void main(String[] args) {

        ArrayList<double[]> datasetTreino = ReadCSV.readCSV("src/main/resources/datasets/dataset.csv");
        ArrayList<double[]> labelsTreino = ReadCSV.readCSV("src/main/resources/datasets/labels.csv");

        ArrayList<double[]> datasetTreinoNormalizado = new ArrayList<>();

        for(double[] dataset : datasetTreino) {
            double[] datasetNormal = new double[dataset.length];
            for(int i=0; i<dataset.length; i++) {
                if(dataset[i] < 0.0){
                    datasetNormal[i] = 0.0;
                }
                else if(dataset[i] > 1.0){
                    datasetNormal[i] = 1.0;
                }
                else{
                    datasetNormal[i] = dataset[i];
                }
            }
            datasetTreinoNormalizado.add(datasetNormal);
        }

        int validationSize = (int) (datasetTreino.size() * 0.2);
        ArrayList<double[]> datasetValidacao = new ArrayList<>(datasetTreinoNormalizado.subList(0, validationSize));
        ArrayList<double[]> labelsValidacao = new ArrayList<>(labelsTreino.subList(0, validationSize));

        ArrayList<double[]> datasetTreinoNormal = new ArrayList<>(datasetTreinoNormalizado.subList(validationSize, datasetTreinoNormalizado.size()));
        ArrayList<double[]> labelsTreinoNormal = new ArrayList<>(labelsTreino.subList(validationSize, labelsTreino.size()));

        NeuralNetwork redeNeural = new NeuralNetwork(400, 1, 1, 1);
        int epocas = 180;
        double melhorPerdaValidacao = Double.MAX_VALUE;
        int paciencia = 10;
        int epocaSemMelhoria = 0;

        double perdaTreino = 0.0;
        for (int n = 0; n < epocas; n++) {

            for (int i = 0; i < datasetTreinoNormal.size(); i++) {
                redeNeural.train(datasetTreinoNormal.get(i), labelsTreinoNormal.get(i));
                perdaTreino += redeNeural.calculateLoss(datasetTreinoNormal.get(i), labelsTreinoNormal.get(i));
            }
            perdaTreino /= datasetTreinoNormal.size();

            double perdaValidacao = 0.0;
            for (int i = 0; i < datasetValidacao.size(); i++) {
                perdaValidacao += redeNeural.calculateLoss(datasetValidacao.get(i), labelsValidacao.get(i));
            }
            perdaValidacao /= datasetValidacao.size();

            int d = n+1;

            System.out.println("Época: " + d + " | Perda de Treino: " + perdaTreino + " | Perda de Validação: " + perdaValidacao);

            if (perdaValidacao < melhorPerdaValidacao) {
                melhorPerdaValidacao = perdaValidacao;
                epocaSemMelhoria = 0;
            } else {
                epocaSemMelhoria++;
            }

            if (epocaSemMelhoria >= paciencia) {
                System.out.println("Early stopping após " + d + " épocas devido à falta de melhoria na perda de validação.");
                break;
            }
        }

        System.out.println("Treino concluído!");

        FileReaderAndWriter.writeToFile(redeNeural, "src/main/resources/models/trainedNeuralNetwork.json");
    }

}
