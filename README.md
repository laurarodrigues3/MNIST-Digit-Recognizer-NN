# Neural Network for MNIST Binary Classification

A Java implementation of a feedforward neural network designed for binary classification tasks on MNIST digit images. This project demonstrates a complete machine learning workflow from training to inference, including model persistence and validation techniques. This project was developed as part of a university Artificial Intelligence course.

## Overview

This neural network is specifically configured for binary classification (0 or 1) using 20x20 pixel images from the MNIST dataset. The implementation includes:

- **Feedforward neural network** with configurable architecture
- **Backpropagation algorithm** for training
- **Multiple activation functions** (Sigmoid, ReLU, Tanh)
- **Model persistence** (save/load trained models as JSON)
- **Early stopping** mechanism to prevent overfitting
- **Training and validation split** for model evaluation

## Project Structure

```
neural_network_MNIST/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Main.java                    # Inference: Use trained model for predictions
│   │   │   ├── MainTreino.java              # Training: Train the neural network
│   │   │   └── basicneuralnetwork/
│   │   │       ├── NeuralNetwork.java       # Core neural network implementation
│   │   │       ├── WrongDimensionException.java
│   │   │       ├── activationfunctions/     # Activation function implementations
│   │   │       │   ├── ActivationFunction.java
│   │   │       │   ├── ActivationFunctionFactory.java
│   │   │       │   ├── SigmoidActivationFunction.java
│   │   │       │   ├── ReLuActivationFunction.java
│   │   │       │   └── TanhActivationFunction.java
│   │   │       └── utilities/               # Utility classes
│   │   │           ├── FileReaderAndWriter.java  # Model serialization
│   │   │           ├── MatrixUtilities.java
│   │   │           ├── ReadCSV.java         # CSV data loading
│   │   │           └── InterfaceAdapter.java
│   │   └── resources/
│   │       ├── datasets/
│   │       │   ├── dataset.csv              # Training data (400 features per sample)
│   │       │   └── labels.csv               # Training labels (0 or 1)
│   │       └── models/
│   │           └── trainedNeuralNetwork.json # Saved trained model
│   └── pom.xml                              # Maven configuration
```

## Requirements

- **Java JDK 8** or higher
- **Maven 3.x** for dependency management

## Dependencies

The project uses the following external libraries (managed by Maven):

- **EJML (Efficient Java Matrix Library) 0.33**: For matrix operations
- **Gson 2.8.9**: For JSON serialization/deserialization of neural network models

## Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd neural_network_MNIST
   ```

2. **Build the project using Maven:**
   ```bash
   mvn clean compile
   ```

3. **Package the project (optional):**
   ```bash
   mvn package
   ```
   This creates a JAR file with all dependencies in the `target/` directory.

## Usage

### Training the Neural Network

To train a new neural network model, run the `MainTreino` class:

```bash
mvn exec:java -Dexec.mainClass="MainTreino"
```

Or compile and run directly:
```bash
javac -cp "target/classes:target/dependency/*" src/main/java/MainTreino.java
java -cp "target/classes:target/dependency/*:." MainTreino
```

**What happens during training:**
1. Loads training data from `src/main/resources/datasets/dataset.csv`
2. Loads labels from `src/main/resources/datasets/labels.csv`
3. Normalizes input data to the range [0, 1]
4. Splits data into training (80%) and validation (20%) sets
5. Creates a neural network with architecture: **400 input nodes → 1 hidden layer (1 node) → 1 output node**
6. Trains for up to 180 epochs with early stopping (patience: 10 epochs)
7. Saves the trained model to `src/main/resources/models/trainedNeuralNetwork.json`

**Training output:**
The training process prints the epoch number, training loss, and validation loss for each epoch:
```
Época: 1 | Perda de Treino: 0.234 | Perda de Validação: 0.198
Época: 2 | Perda de Treino: 0.187 | Perda de Validação: 0.156
...
```

### Making Predictions

To use a trained model for predictions, run the `Main` class:

```bash
mvn exec:java -Dexec.mainClass="Main"
```

Or compile and run directly:
```bash
javac -cp "target/classes:target/dependency/*" src/main/java/Main.java
java -cp "target/classes:target/dependency/*:." Main
```

**Input format:**
- Enter 400 comma-separated values (normalized between 0 and 1) representing a 20x20 image
- Example: `0,0,0,0.5,0.8,1.0,0.9,0.3,0,...` (400 values total)

**Output:**
- Prints `1` if the predicted probability is ≥ 0.5
- Prints `0` if the predicted probability is < 0.5

**Example:**
```bash
$ java Main
0,0,0,0.5,0.8,1.0,0.9,0.3,0,...  # (400 values)
1
```

## Neural Network Architecture

The default architecture used in this project:

- **Input Layer**: 400 nodes (20×20 pixel image flattened)
- **Hidden Layer**: 1 layer with 1 node
- **Output Layer**: 1 node (binary classification)
- **Activation Function**: Sigmoid (default)
- **Learning Rate**: 0.1 (default)

### Customizing the Architecture

You can modify the network architecture in `MainTreino.java`:

```java
// Current: 400 input, 1 hidden layer, 1 hidden node, 1 output
NeuralNetwork redeNeural = new NeuralNetwork(400, 1, 1, 1);

// Example: 400 input, 2 hidden layers, 10 hidden nodes each, 1 output
NeuralNetwork redeNeural = new NeuralNetwork(400, 2, 10, 1);
```

### Changing Activation Function

```java
redeNeural.setActivationFunction(ActivationFunction.RELU);  // or TANH
```

### Adjusting Learning Rate

```java
redeNeural.setLearningRate(0.01);  // Lower learning rate for finer adjustments
```

## Data Format

### Training Data (`dataset.csv`)
- Each row represents one sample (image)
- 400 comma-separated values per row (flattened 20×20 image)
- Values should be normalized to [0, 1] range

### Labels (`labels.csv`)
- One label per row
- Binary values: `0` or `1`
- Must match the number of rows in `dataset.csv`

## Model Persistence

Trained models are saved as JSON files using Gson. The model includes:
- Network architecture (input/hidden/output nodes)
- Weight matrices
- Bias vectors
- Learning rate
- Activation function type

**Save a model:**
```java
FileReaderAndWriter.writeToFile(neuralNetwork, "myModel");
```

**Load a model:**
```java
NeuralNetwork loaded = FileReaderAndWriter.readFromFile("src/main/resources/models/trainedNeuralNetwork.json");
```

## Training Features

### Early Stopping
The training includes early stopping to prevent overfitting:
- Monitors validation loss
- Stops training if validation loss doesn't improve for 10 consecutive epochs
- Saves the best model based on validation performance

### Loss Calculation
Uses Mean Squared Error (MSE) as the loss function:
```
MSE = (1/n) * Σ(target - output)²
```

## Key Classes

### `NeuralNetwork`
Core class implementing the neural network:
- `guess(double[] input)`: Makes a prediction
- `train(double[] input, double[] target)`: Trains on a single sample
- `calculateLoss(double[] input, double[] target)`: Calculates MSE loss
- `setLearningRate(double rate)`: Adjusts learning rate
- `setActivationFunction(String function)`: Changes activation function

### `ReadCSV`
Utility for loading CSV data files into `ArrayList<double[]>`.

### `FileReaderAndWriter`
Handles serialization and deserialization of neural network models to/from JSON.

## Limitations

- Currently configured for binary classification (0/1) only
- Fixed input size of 400 features (20×20 images)
- Single output node
- Basic architecture (1 hidden layer with 1 node by default)

## Future Improvements

Potential enhancements:
- Support for multi-class classification
- Configurable network architecture via configuration file
- Additional optimization algorithms (Adam, RMSprop)
- Batch training support
- Data augmentation
- Visualization tools for training progress

## Author

**Laura Rodrigues**

## License

This project is provided as-is for educational purposes.

---

*This README was generated by AI.*


