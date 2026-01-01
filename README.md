I'll help you create a README.md file for your Percolation assignment. Here's a comprehensive one:

```markdown
# Percolation Problem Solution

## Описание

Это решение задачи перколяции (Percolation) в рамках курса "Алгоритмы, часть I" на Coursera. Проект содержит две
основные части:

- [Percolation.java](cci:7://file:///C:/Users/Legion/Downloads/percolation/Percolation.java:0:0-0:0) - моделирование
  системы перколяции
- [PercolationStats.java](cci:7://file:///C:/Users/Legion/Downloads/percolation/PercolationStats.java:0:0-0:0) -
  статистический анализ порога перколяции

## Запуск

### Компиляция

```bash
javac -cp ".;.lift/algs4.jar" *.java
```

### Запуск визуализатора

```bash
java -cp ".;.lift/algs4.jar" PercolationVisualizer input10.txt
```

### Запуск статистического анализа

```bash
java -cp ".;.lift/algs4.jar" PercolationStats 200 100
```

Где:

- 200 - размер сетки (n×n)
- 100 - количество испытаний

## Структура проекта

- [Percolation.java](cci:7://file:///C:/Users/Legion/Downloads/percolation/Percolation.java:0:0-0:0) - реализация модели
  перколяции
- [PercolationStats.java](cci:7://file:///C:/Users/Legion/Downloads/percolation/PercolationStats.java:0:0-0:0) -
  статистический анализ
- `PercolationVisualizer.java` - визуализатор (если есть)
- `input*.txt` - тестовые файлы

## Методы

### Percolation

- [Percolation(int n)](cci:2://file:///C:/Users/Legion/Downloads/percolation/Percolation.java:3:0-134:1) - создает сетку
  n×n
- [open(int row, int col)](cci:1://file:///C:/Users/Legion/Downloads/percolation/Percolation.java:5:4-43:5) - открывает
  ячейку (row, col)
- `boolean isOpen(int row, int col)` - открыта ли ячейка
- `boolean isFull(int row, int col)` - заполнена ли ячейка
- `int numberOfOpenSites()` - количество открытых ячеек
- `boolean percolates()` - происходит ли перколяция

### PercolationStats

- [PercolationStats(int n, int trials)](cci:2://file:///C:/Users/Legion/Downloads/percolation/PercolationStats.java:3:0-74:1) -
  проводит trials испытаний на сетке n×n
- `double mean()` - среднее значение порога перколяции
- `double stddev()` - стандартное отклонение
- `double confidenceLo()`, [confidenceHi()](cci:1://file:///C:/Users/Legion/Downloads/percolation/PercolationStats.java:29:4-30:34) -
  границы 95% доверительного интервала

## Пример вывода

```
Размер сетки: 200x200
Количество испытаний: 100
Среднее значение порога перколяции: 0.592993
Стандартное отклонение: 0.008368
95% доверительный интервал: [0.591354, 0.594631]
```

## Примечания

- Для работы требуется библиотека algs4.jar
- Индексация ячеек начинается с (1,1) в верхнем левом углу
- Решена проблема обратного разлива
