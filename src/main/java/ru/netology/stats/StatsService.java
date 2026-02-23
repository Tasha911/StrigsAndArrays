package ru.netology.stats;

public class StatsService {

    public long sumOfSales(long[] sales) { // 1. Сумма всех продаж
        long sum = 0; // сумма продаж до подсчета
        for (long num : sales) { // для каждого Long числа num в массиве sales
            sum += num; // считаем сумму продаж во всех месяцах
        }
        return sum; // возвращаем сумму продаж во всех месяцах
    }

    public long averageSales(long[] sales) { // 2. Средний объем продаж
        long sum = sumOfSales(sales); // сумма продаж во всех месяцах (см.п.1)

        return sum / sales.length; // возвращаем средний объем продаж за весь период (делим сумму на количество месяцев)
    }

    public int maxSales(long[] sales) { // 3. Месяц, в котором бали максимальные продажи
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) { // перебор месяцев i в массиве sales от 0+1 до конца длины массива
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж больше
                maxMonth = i; // запомним его как максимальный
            }
        }
        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minSales(long[] sales) { // 4. Месяц, в котором бали минимальные продажи
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) { // перебор месяцев i в массиве sales от 0+1 до конца длины массива
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }
        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int belowAverage(long[] sales) { // 5. Кол-во месяцев, когда объем продаж был ниже среднего
        long average = averageSales(sales); // средний объем продаж (см.п.2)
        int monthBelowAverage = 0;
        for (long num : sales) { // для каждого Long числа num в массиве sales
            if (num < average) { // если в рассматриваемом месяце продаж ниже среднего
                monthBelowAverage++; // посчитать количество месяцев с продажами ниже среднего
            }
        }
        return monthBelowAverage; // возвращаем rол-во месяцев, когда объем продаж был ниже среднего
    }

    public int aboveAverage(long[] sales) { // 6. Кол-во месяцев, когда объем продаж был выше среднего
        long average = averageSales(sales); // средний объем продаж (см.п.2)
        int monthAboveAverage = 0;
        for (long num : sales) { // для каждого Long числа num в массиве sales
            if (num > average) { // если в рассматриваемом месяце продаж выше среднего
                monthAboveAverage++; // посчитать количество месяцев с продажами выше среднего
            }
        }
        return monthAboveAverage; // возвращаем rол-во месяцев, когда объем продаж был выше среднего
    }
}
