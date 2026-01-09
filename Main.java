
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

        int ageFromLessThan5 = 4;
        if (ageFromLessThan5 < 5) {
            System.out.println("Если возраст  ребенка равен " + ageFromLessThan5 + ", то  он не может кататься на аттракционе.");
        } else {
            System.out.println("Если больше 5 лет, то может каталься на аттракционев в присутвствии взрослого");
        }
        int ageFrom5To14 = 6;
        if (ageFrom5To14 > 5 && ageFrom5To14 < 14) {
            System.out.println("Если возраст  ребенка равен " + ageFrom5To14 + ", то  он   может кататься на аттракционе в сопровождении  взрослого.");
        } else {
            System.out.println("Если больше 14 лет, то может кататься без  сопровождения взрослого");
        }
        int ageFromMoreThan14 = 14;
        if (ageFromMoreThan14 >= 14) {
            System.out.println("Если возраст  ребенка равен " + ageFromMoreThan14 + ", то  он   может кататься на " +
                    "аттракционе  без  сопровождения взрослого.");
        } else {
            System.out.println("Если меньше 14 лет, то может кататься, но в  сопровождении взрослого ");
        }
        System.out.println("Задание 6 ");

        int place = 5;
        if (place > 60) {
            System.out.println(" место стоячее ");
        }
        else if (place < 60) {
            System.out.println(" место сидячее ");
        } else {
            System.out.println(" вагон уже полностью забит ");
        }
        System.out.println("Задание 7 ");

        int one = 1;
        int two = 2;
        int three = 3;
        if (one > two && one > three) {
            System.out.println("Максимальное число равное " + one);
        } else if (two > one && two > three) {
            System.out.println("Максимальное число равное " + three);
        } else if (three > one && three > two) {
            System.out.println("Максимальное число равное " + three);
            System.out.println("end");
        }
    }
}
