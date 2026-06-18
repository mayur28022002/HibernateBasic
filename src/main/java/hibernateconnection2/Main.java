package hibernateconnection2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Product p = new Product();
        // ❌ Do NOT set ID
        //p.setId(101);

        p.setName("Laptopbag");
        p.setPrice(1000.0);
        p.setExpirydate(LocalDate.of(2025, 12, 18));
        p.setQuantity(25);

        // ProductDao.insert(p);
        // ProductDao.fetchByPrice(5000.0);
        //ProductDao.findByQuantityAndPrice(20,50000.0);
        //ProductDao.findByQuantity(25);
       // ProductDao.findById(1);
        ProductDao.sortByPriceAsc(1000.0);
        ProductDao.Bill();
    }
}
