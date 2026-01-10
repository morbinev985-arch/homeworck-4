
public class Main {
    public static void main(String[] args) {

        System.out.println("Задание 1 ");

        int age = 18;
        if (age >= 18) {
            System.out.println(" человеку 18 или больше лет ");
        } else {
            System.out.println(" возраст совершеннолетия еще не наступил, нужно немного подождать. ");
        }
        System.out.println(" Задание 2 ");

        int temperature = 4;
        if (temperature <= 5) {
            System.out.println("пора надеть шапку");
        } else {
            System.out.println("Сегодня тепло - можно идти без шапки");
        }

        System.out.println("Задание 3 ");

        int speed = 60;
        if (speed > 60) {
            System.out.println(" скорость превышена");
        } else {
            System.out.println(" превышения скорости нет");
        }

        System.out.println("Задание 4 ");

        int years = 28;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в детский сад");
        } else if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в школу");
        } else if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + ", то его место в университете");
        } else if (years > 24) {
            System.out.println("Если возраст человека равен " + years + ", то ему пора ходить на работу");
        }
        System.out.println("Задание 5 ");

        int age1 = 3;
        if (age1 < 5) {
            System.out.println("Если возраст ребенка равен " + age1 + ", то ему нельзя кататься на аттракционе");
        } else if (age1 <= 14) {
            System.out.println("Если возраст ребенка равен " + age1 + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        } else {
            System.out.println("Если возраст ребенка равен " + age1 + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        System.out.println("Задание 6 ");

        int capacity = 102;
        int seatedSeats = 60;
        int currentPassengers = 103;

        if (currentPassengers < capacity) {
            int standingPlaces = capacity - seatedSeats;

            if (currentPassengers < seatedSeats) {
                System.out.println("Есть сидячие места");
            } else {
                System.out.println("Все сидячие места заняты, есть стоячие");
            }
        } else {
            System.out.println("Вагон полностью забит");
        }
        System.out.println("Задание 7 ");

        int one = 1;
        int two = 2;
        int three = 3;
        if (one > two && one > three) {
            System.out.println("Максимальное число равное " + one);
        } else if (two > one && two > three) {
            System.out.println("Максимальное число равное " + three);
        } else {
            System.out.println("Максимальное число равное " + three);
            System.out.println("end");
        }
    }
}
