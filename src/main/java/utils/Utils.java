package utils;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Utils {

    public static String randomString() {
        return randomString(10);
    }

    public static String randomString(int length) {
        Random random = new Random();
        int leftLimit = 97;
        int rightLimit = 122;
        StringBuilder buffer = new StringBuilder(length);

        for(int i = 0; i < length; ++i) {
            int randomLimitedInt = leftLimit + (int)(random.nextFloat() * (float)(rightLimit - leftLimit + 1));
            buffer.append(Character.toChars(randomLimitedInt));
        }

        return buffer.toString();
    }

    public static int randomInt(int origin, int bound){
        return ThreadLocalRandom.current().nextInt(origin, bound);
    }

    public static int randomInt(int bound){
        return ThreadLocalRandom.current().nextInt(bound);
    }

    public static String randomPhone(){
        Random random = new Random();
        String[] codes = {"901", "908", "918", "977"};

        String code = codes[random.nextInt(codes.length)];
        int part1 = randomInt(100, 1000);
        int part2 = randomInt(10, 100);
        int part3 = randomInt(10, 100);

        return String.format("+7 %s, %03d-%02d-%02d", code, part1, part2, part3);
    }

    public static String randomAddress(){
        Random random = new Random();
        String[] cities = {"Москва", "Санкт-Петербург", "Новосибирск"};
        String[] streets = {"Ленина", "Советская", "Пушкина"};

        String city = cities[random.nextInt(cities.length)];
        String street = streets[random.nextInt(streets.length)];
        int houseNum = randomInt(1, 100);
        int flatNum = randomInt(1, 100);

        return String.format("%s, %s, д.%d, кв.%d", city, street, houseNum, flatNum);
    }

    public static String randomDate(){
        int year = randomInt(2020, 2030);
        int month = randomInt(1, 13);
        int day = randomInt(1, 29);

        return String.format("%d-%d-%d", year, month, day);
    }

    public static String[] randomColor(){
        String[] colors = {"BLACK", "GREY"};

        int size = randomInt(1, 3);
        String[] result = new String[size];

        for (int i = 0; i < size; i++){
            int index = randomInt(colors.length);
            result[i] = colors[index];
        }

        return result;
    }
}