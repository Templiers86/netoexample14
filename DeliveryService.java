import java.util.Map;
import java.util.Set;

public class DeliveryService {

    protected Map<Address, Integer> prices;

    public DeliveryService(Map<Address, Integer> prices) {
        this.prices = prices;

    }

    public int calculateCost(String country, String city, int weight) {
        Address address = new Address(country, city);
        Integer costPerKg = prices.get(address);
        if (costPerKg == null) return -1;
        return costPerKg * weight;


    }
}