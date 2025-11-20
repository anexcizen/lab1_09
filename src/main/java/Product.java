public class Product {
    public String name;
    public double price;
    public Category category;
    public String image;
    public String components;              // состав
    public boolean isAvaible;              // в наличии
    public int time;                       //время готовки

    public Product(String name, Category category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }
}
