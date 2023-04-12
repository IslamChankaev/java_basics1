public class Basket {

    private static int count;
    private String items = "";
    private static int totalPrice;
    private int limit;
    private double totalWeight;
    public static int totalCount;
    public static int averagePrise;
    public static int averageBasketPrice;
    public static int quantityBasket = 3;

    public Basket() {
        increaseCount(1);
        items = "Список товаров:";
        this.limit = 1000000;
    }

    public Basket(int limit) {
        this();
        this.limit = limit;
    }

    public Basket(String items, int totalPrice) {
        this();
        this.items = this.items + items;
        this.totalPrice = totalPrice;
    }

    public static int getCount() {
        return count;
    }

    public static int increaseCount(int count) {
        Basket.count = Basket.count + count;
        return count;
    }

    public void add(String name, int price) {
        add(name, price,count);
    }

    public void add(String name, int price, int count) {
        boolean error = false;
        if (contains(name)) {
            error = true;
        }

        if (totalPrice + count * price >= limit) {
            error = true;
        }

        if (error) {
            System.out.println("Error occured :(");
            return;
        }

        items = items + "\n" + name + " - " +
            count + " шт. - " + price;
        totalPrice = totalPrice + count * price;
        totalCount += count;
        averagePrise = totalPrice / totalCount;
        averageBasketPrice = totalPrice / quantityBasket;


    }



    public void add(String name, int price, int count, double weight){
        items = items + "\n" + name + " - " + count + " шт. - " + price + " - " + weight;
        totalWeight = totalWeight + count * weight;

    }

    public void clear() {
        items = "";
        totalPrice = 0;
    }

    public int getTotalPrice() {
        return totalPrice;
    }
    public double getTotalWeight(){return totalWeight;}

    public boolean contains(String name) {
        return items.contains(name);
    }

    public void print(String title) {
        System.out.println(title);
        if (items.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println(items);
            System.out.println("Общая стоимость");
            System.out.println(totalPrice);
            System.out.println("Общее количество");
            System.out.println(totalCount);
            System.out.println("Средняя стоимость товаров");
            System.out.println(averagePrise);
            System.out.println("Средняя стоимость корзин");
            System.out.println(averageBasketPrice);

        }
    }
}
