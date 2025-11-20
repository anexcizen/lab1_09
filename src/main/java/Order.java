public class Order {
    public int clientNumb;             //номер заказа для клиента
    public int numb;                   //номер заказа для внутренней системы
    public String time;
    public double summa;
    public boolean isOut;              //на вынос?
    private ProductInOrder[] products = new ProductInOrder[100];
    public String status;          //оплачен или че

    private int productCount = 0;

    void changeProduct(Product product, int count) {                //добавить в заказ/ изменить количество/ удалить из заказа
        status = "Оформление заказа...";
        for (int i = 0; i < productCount; i++) {
            if (products[i].product.name.equals(product.name)) {
                if (count != 0) {
                    products[i].count = count;
                    return;
                } else {
                    if (i != productCount - 1) {
                        products[i] = products[productCount - 1];
                    }
                    products[productCount - 1] = null;
                    productCount--;
                    return;
                }
            }
        }
        products[productCount++] = new ProductInOrder(product, count);

    }

    void payment() {
        summa = 0;
        for (int i = 0; i < productCount; i++) {
            summa += products[i].count * products[i].product.price;
        }
        status = "Оплачено!";
    }

    void getOrder() {
        status = "Заказ получен!";
    }

    public String toString() {                                      // распечатка заказа
        String result = "" + clientNumb + ", " + summa + ", " + status + ": ";            //перевод в строку
        for (int i = 0; i < productCount; ++i) {
            result += products[i].product.name + " - " + products[i].count + ", ";
        }
        return result;
    }
}
