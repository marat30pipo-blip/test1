public class OzonMain {
    public static void main(String[] args) {
        Customer customer = new Customer("i175965", "Marat");

        Seller nike = new Seller("Nike");
        Seller adidas = new Seller("Adidas");

        Product p0 = new Product(nike, "001", "Кроссовки Найк", 13000);
        Product p1 = new Product(nike, "002", "Кроссовки Наййк размер 40", 10000);
        Product p2 = new Product(nike, "022", "Кроссовки Адидас", 14000);
        Product p3 = new Product(nike, "024", "Футболка Адидас", 2000);

        Order order = new Order(1, customer, "Казань Кремлевская 35", "08.11.2025");

        order.changeProductCount(p0, 2);
        order.changeProductCount(p1, 10);
        order.changeProductCount(p2, 1);
        order.changeProductCount(p3, 5);

        System.out.println(order);

        order.changeProductCount(p1, 0);

        order.changeProductCount(p2, 6);
        System.out.println(order);
        order.changeProductCount(p3, 0);

        order.changeProductCount(p1, 2);
        System.out.println(order);
        order.getProduct(p2, "09.11.2025");

    }
}
