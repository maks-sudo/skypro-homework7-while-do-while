//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задание 1
        int firstFriday = 3;

        for (int i = firstFriday; i <= 31; i += 7) {
            System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }

        // Задание 2
        int totalDistance = 42195;
        int step = 500;
        int distanceCovered = 0;

        // do-while
        do {
            int distanceLeft = totalDistance - distanceCovered;
            System.out.println("Держитесь! Осталось " + distanceLeft + " метров.");
            distanceCovered += step;
        } while (distanceCovered <= totalDistance);

        // for
        for (distanceCovered = 0; distanceCovered <= totalDistance; distanceCovered += step) {
            int distanceLeft = totalDistance - distanceCovered;
            System.out.println("Держитесь! Осталось " + distanceLeft + " метров.");

        }

        // Задание 3
        // while
        int budget = 1999;
        int day = 1;

        while (budget >= 100) {
            if (day % 5 == 0) {
                day++;
                continue;
            }
            budget -= 100;
            day++;
        }

        System.out.println("На парковку хватит на " + (day - 1) + " дней.");

        // for
        budget = 1350;
        for (day = 1; budget >= 100; day++) {
            if (day % 5 == 0) {
                continue;
            }
            budget -= 100;
        }

        System.out.println("На парковку хватит на " + (day - 1) + " дней.");

        // Задание 4
        int month = 0;
        double total = 0;
        int monthlyDeposit = 15000;
        double targetAmount = 12_000_000;

        while (true) {
            month++;
            total += monthlyDeposit;

            if (month % 6 == 0) {
                total += total * 0.07;
            }

            System.out.println("Месяц " + month + ": сумма накоплений = " + (int) total + " ₽");

            if (total >= targetAmount) {
                break;
            }
        }

        // Задание 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена на 2 минуты.");
                minute += 2;

                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }

                continue;
            }

            charge += 2;
            if (charge > 100) {
                charge = 100;
            }
        }

        System.out.println("Время зарядки составило " + minute + " минут.");
    }
}