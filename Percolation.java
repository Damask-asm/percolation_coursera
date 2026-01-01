import edu.princeton.cs.algs4.WeightedQuickUnionUF;


public class Percolation {

    private final boolean[][] open;
    private final WeightedQuickUnionUF uf;
    private final WeightedQuickUnionUF ufNoBottom;
    private final int size;
    private final int top;
    private final int bottom;

    private int opensites;

    // Создает сетку n на n, при этом все участки изначально заблокированы.
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException();
        }
        this.opensites = 0;
        this.size = n;
        this.open = new boolean[n + 1][n + 1];
        int count = (n * n) + 2;

        this.top = 0;
        this.bottom = count - 1;
        this.uf = new WeightedQuickUnionUF(count);
        this.ufNoBottom = new WeightedQuickUnionUF(count - 1);
    }

    // Преобразует 2D координаты в 1D индекс для union-find
    private int getIndex(int row, int col) {
        return (row - 1) * size + col;
    }

    // Открывает сайт (строку, столбец), если он еще не открыт.
    public void open(int row, int col) {
        if (row < 1 || row > size || col < 1 || col > size) {
            throw new IllegalArgumentException("Row or column is out of bounds");
        }

        if (isOpen(row, col)) {
            return; // Уже открыт, ничего не делаем
        }
        this.open[row][col] = true;
        this.opensites++;

        int index = getIndex(row, col);

        if (row == 1) {
            this.uf.union(this.top, index);
            this.ufNoBottom.union(this.top, index);
        }
        if (row == this.size) {
            this.uf.union(this.bottom, index);
        }

        // Проверяем и соединяем с верхним соседом
        if (row > 1 && isOpen(row - 1, col)) {
            int neighborIndex = getIndex(row - 1, col);
            uf.union(index, neighborIndex);
            ufNoBottom.union(index, neighborIndex);
        }

        // Проверяем и соединяем с нижним соседом
        if (row < size && isOpen(row + 1, col)) {
            int neighborIndex = getIndex(row + 1, col);
            uf.union(index, neighborIndex);
            ufNoBottom.union(index, neighborIndex);
        }

        // Проверяем и соединяем с левым соседом
        if (col > 1 && isOpen(row, col - 1)) {
            int neighborIndex = getIndex(row, col - 1);
            uf.union(index, neighborIndex);
            ufNoBottom.union(index, neighborIndex);
        }

        // Проверяем и соединяем с правым соседом
        if (col < size && isOpen(row, col + 1)) {
            int neighborIndex = getIndex(row, col + 1);
            uf.union(index, neighborIndex);
            ufNoBottom.union(index, neighborIndex);
        }
    }

    public boolean isOpen(int row, int col) {
        if (row < 1 || row > size || col < 1 || col > size) {
            throw new IllegalArgumentException("Row or column is out of bounds");
        }
        return this.open[row][col];
    }

    // Сайт (строка, столбец) заполнен?
    public boolean isFull(int row, int col) {
        if (row < 1 || row > size || col < 1 || col > size) {
            throw new IllegalArgumentException("Row or column is out of bounds");
        }

        if (!isOpen(row, col)) {
            return false;
        }

        return this.ufNoBottom.find(this.top) == this.ufNoBottom.find(getIndex(row, col));
    }

    // возвращает количество открытых сайтов
    public int numberOfOpenSites() {
        return this.opensites;
    }

    // Происходит ли в системе перколяция?
    public boolean percolates() {
        return this.uf.find(this.top) == this.uf.find(this.bottom);
    }

    // тестовый клиент (необязательно)
    public static void main(String[] args) {
        // Создаем сетку 3x3
        int n = 3;
        Percolation p = new Percolation(n);

        System.out.println("Открываем сайты...");

        // Открываем некоторые сайты (1-индексация!)
        p.open(1, 1); // Верхний левый угол
        p.open(2, 1); // Под ним
        p.open(2, 2); // По диагонали
        p.open(3, 3); // Правый нижний угол

        // Выводим информацию о состоянии
        System.out.println("Количество открытых сайтов: " + p.numberOfOpenSites());
        System.out.println("Проверка перколяции: " + p.percolates());

        // Проверяем, какие сайты заполнены
        System.out.println("\nПроверка заполненности сайтов:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("Сайт [%d][%d]: %s, %s%n",
                                  i, j,
                                  p.isOpen(i, j) ? "открыт" : "закрыт",
                                  p.isFull(i, j) ? "заполнен" : "не заполнен");
            }
        }

        // Открываем ещё один сайт, чтобы создать перколяцию
        System.out.println("\nОткрываем дополнительный сайт...");
        p.open(3, 2);

        // Проверяем перколяцию снова
        System.out.println(
                "Проверка перколяции после открытия дополнительного сайта: " + p.percolates());
    }
}