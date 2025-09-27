import com.sun.security.jgss.GSSUtil;

import java.util.*;

public class main {

    public static void main(String[] args) {


        Address addr1 = new Address("Россия", "Москва");
        Address addr2 = new Address("Россия", "Казань");
        Address addr3 = new Address("Россия", "Лысые Пеньки");
        Address addr4 = new Address("Россия", "Владивосток");
        Address addr5 = new Address("Беларусь", "Минск");
        Address addr6 = new Address("Казахстан", "Астана");
        Address addr7 = new Address("Северная Корея", "Пхеньян");

        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(addr1, 100);
        costPerAddress.put(addr2, 200);
        costPerAddress.put(addr3, 200);
        costPerAddress.put(addr4, 210);
        costPerAddress.put(addr5, 220);
        costPerAddress.put(addr6, 205);
        costPerAddress.put(addr7, 300);

        DeliveryService service = new DeliveryService(costPerAddress);

        int totalCost = 0;
        Set<String> countries = new HashSet<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("Заполнение нового заказа.");

        while (true) {
            System.out.println("Введите страну: ");
            String country = sc.nextLine();
            if ("end".equals(country)) {
                break;
            }
            System.out.println("Введите город: ");
            String city = sc.nextLine();

            System.out.println("ВВедите вес товара (кг.): ");
            String EnteredWeight = sc.nextLine();
            int weight;
            weight = Integer.parseInt(EnteredWeight);

            if (weight <= 0) {
                System.out.println("Вес должен быть положительный. ");
                continue;
            }

            int cost = service.calculateCost(country, city, weight);
            if (cost == -1) {
                System.out.println("Нет такого адреса");
                continue;
            } else {
                totalCost += cost;
                countries.add(country);

            }

            System.out.println("Стоймость доставки: " + cost + " руб. ");
            System.out.println("Общая сумма всех доставок: " + totalCost + " руб. ");
            System.out.println("Посещённые страны: " + countries);
        }
    }
}


