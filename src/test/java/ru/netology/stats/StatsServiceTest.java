package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StatsServiceTest {

    @Test
    void sumOfSales() {  // 1. Тест для Суммы всех продаж
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 180;
        long actualSum = service.sumOfSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void averageSales() {  // 2. Тест для Среднего объема продаж
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 15;
        long actualSum = service.averageSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void maxSales() {  // 3. Тест для Месяца, в котором бали максимальные продажи
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 8;
        long actualSum = service.maxSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void minSales() {  // 4. Тест для Месяца, в котором бали минимальные продажи
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 9;
        long actualSum = service.minSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void belowAverage() {  // 5. Тест для Кол-ва месяцев, когда объем продаж был ниже среднего
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 5;
        long actualSum = service.belowAverage(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void aboveAverage() {   // 6. Тест для Кол-ва месяцев, когда объем продаж был выше среднего
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSum = 5;
        long actualSum = service.aboveAverage(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }
}
