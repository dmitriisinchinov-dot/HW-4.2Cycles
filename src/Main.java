public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println("Task 1");
        int firstFriday = 3;
        for (; firstFriday <= 31; firstFriday = firstFriday + 7) {
            System.out.println("Сегодня пятница " + firstFriday + "-е число. Необходимо подготовить отчёт.");
        }
        // Task 2
        System.out.println("Task 2");
        int runDistance = 42195;
        int meters = 500;
        do {
            System.out.println("Держись, осталось " + runDistance + " метров");
            runDistance = runDistance - meters;
        }
        while (runDistance >= 0);

        // Task 2 other
        System.out.println("Task 2 other");
        int runMeters = 24195;
        int mtrs = 500;
        for (; runMeters > 0; runMeters = runMeters - mtrs) {
            System.out.println("Держись, осталось " + runMeters + " метров");
        }
        //Task 3
        System.out.println("Task 3");
        int day = 0;
        int money = 2000;
        while (money > 0) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            money = money - 100;
            System.out.println(day);
        }
        // Task 3 other
        System.out.println("Task 3 other");
        int cash = 2000;
        for (int days = 1; cash > 0; days++) {
            if (days % 5 == 0) {
                continue;
            }
            cash = cash - 100;
            System.out.println(days);
        }


        // Task 4
        System.out.println("Task 4");
        int month = 0;
        double total = 0;
        while (total < 12_000_000) {
            total = total + 15000;
            if (total >= 12_000_000)
                break;
            month++;
            if (month % 6 == 0) {
                total = total * 1.07;
            }
            System.out.printf("Месяц %d, сумма накоплений %.2f рублей%n ", month, total);
        }
        //Task 5
        System.out.println("Task 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100 && overheats <= 3) {
            charge = charge + 2;
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                minute++;
                charge = charge - 2;
                System.out.println("Перегрев " + overheats);
                continue;
            }
            System.out.println("Заряд " + charge + " %");
            if (overheats == 3) {
                break;
            }
            System.out.println(" Время зарядки составило " + minute + " минут");
        }
    }
}

