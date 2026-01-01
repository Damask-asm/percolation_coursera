import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

public class PercolationStats {
    private static final double CONFIDENCE_95 = 1.96;  // Константа для 95% доверительного интервала
    private final double[] thresholds;  // Массив для хранения порогов перколяции
    private final int trialsCount;      // Количество испытаний

    // Проведение независимых испытаний на сетке n × n
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException();
        }
        this.trialsCount = trials;
        this.thresholds = new double[trials];

        for (int i = 0; i < this.trialsCount; i++) {
            Percolation percolation = new Percolation(n);
            while (!percolation.percolates()) {
                int randomRow = StdRandom.uniform(1, n + 1);
                int randomCol = StdRandom.uniform(1, n + 1);

                percolation.open(randomRow, randomCol);
            }
            thresholds[i] = (double) percolation.numberOfOpenSites() / (n * n);
        }
    }

    // Среднее значение порога перколяции в выборке
    public double mean() {
        return StdStats.mean(thresholds);
    }

    // стандартное отклонение выборки порога перколяции
    public double stddev() {
        if (thresholds.length <= 1) {
            return Double.NaN;
        }
        return StdStats.stddev(thresholds);
    }

    // нижняя граница 95% доверительного интервала
    public double confidenceLo() {
        return mean() - (CONFIDENCE_95 * stddev() / Math.sqrt(thresholds.length));
    }

    // верхняя граница 95% доверительного интервала
    public double confidenceHi() {
        return mean() + (CONFIDENCE_95 * stddev() / Math.sqrt(thresholds.length));
    }

    // Тестовый клиент
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println(
                    "Использование: java PercolationStats <размер сетки> <количество испытаний>");
            return;
        }
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);

        // Создаем объект PercolationStats
        PercolationStats stats = new PercolationStats(n, trials);

        System.out.println("mean() = " + stats.mean());
        System.out.println("stddev() = " + stats.stddev());
        System.out.println(
                "95% confidence interval = [" + stats.confidenceLo() + ", " + stats.confidenceHi()
                        + "]");
    }
}