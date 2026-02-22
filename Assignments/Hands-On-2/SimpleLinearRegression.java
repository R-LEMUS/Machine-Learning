public class SimpleLinearRegression {
    public static void main(String[] args) {

        // DataSet Hardcoded
        double[] advertising = {1, 2, 3, 4, 5};   // X
        double[] sales = {2, 4, 6, 8, 10};        // Y

        int n = advertising.length;

        double sumX = 0;
        double sumY = 0;
        double sumXY = 0;
        double sumX2 = 0;

        // Sumatorias
        for (int i = 0; i < n; i++) {
            sumX += advertising[i];
            sumY += sales[i];
            sumXY += advertising[i] * sales[i];
            sumX2 += advertising[i] * advertising[i];
        }

        // Coeficientes
        double B1 = (n * sumXY - sumX * sumY) /
                    (n * sumX2 - sumX * sumX);

        double B0 = (sumY - B1 * sumX) / n;

        // Imprimir ecuación
        System.out.println("Ecuación de Regresión:");
        System.out.println("Sales = " + B0 + " + " + B1 + " * Advertising");

        // Predicciones
        double[] newAdvertising = {6, 7, 8, 9, 10};

        System.out.println("\nPredicciones:");

        for (double x : newAdvertising) {
            double predictedSales = B0 + B1 * x;
            System.out.println("Advertising: " + x +
                               " -> Sales Predichas: " + predictedSales);
        }
    }
}