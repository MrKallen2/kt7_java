interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Оплата картой на сумму " + amount + " руб.");
    }
}

class SbpPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Оплата через СБП на сумму " + amount + " руб.");
    }
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Оплата наличными на сумму " + amount + " руб.");
    }
}

class PaymentFactory {
    public static Payment create(String type) {
        if (type.equals("card")) {
            return new CardPayment();
        }
        if (type.equals("sbp")) {
            return new SbpPayment();
        }
        if (type.equals("cash")) {
            return new CashPayment();
        }
        throw new IllegalArgumentException("Неизвестный способ оплаты");
    }
}

interface Button {
    void render();
}

interface TextField {
    void render();
}

class LightButton implements Button {
    public void render() {
        System.out.println("Светлая кнопка");
    }
}

class LightTextField implements TextField {
    public void render() {
        System.out.println("Светлое поле ввода");
    }
}

class DarkButton implements Button {
    public void render() {
        System.out.println("Тёмная кнопка");
    }
}

class DarkTextField implements TextField {
    public void render() {
        System.out.println("Тёмное поле ввода");
    }
}

interface UIFactory {
    Button createButton();
    TextField createTextField();
}

class LightFactory implements UIFactory {
    public Button createButton() {
        return new LightButton();
    }
    public TextField createTextField() {
        return new LightTextField();
    }
}

class DarkFactory implements UIFactory {
    public Button createButton() {
        return new DarkButton();
    }
    public TextField createTextField() {
        return new DarkTextField();
    }
}

class Product implements Cloneable {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public Product clone() {
        try {
            return (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

class Order {
    private String customerName;
    private String address;
    private String product;
    private int quantity;
    private String comment;

    private Order(Builder builder) {
        this.customerName = builder.customerName;
        this.address = builder.address;
        this.product = builder.product;
        this.quantity = builder.quantity;
        this.comment = builder.comment;
    }

    public void print() {
        System.out.println("Заказ:");
        System.out.println("  Покупатель: " + customerName);
        System.out.println("  Адрес: " + address);
        System.out.println("  Товар: " + product);
        System.out.println("  Количество: " + quantity);
        System.out.println("  Комментарий: " + comment);
    }

    public static class Builder {
        private String customerName;
        private String address;
        private String product;
        private int quantity;
        private String comment;

        public Builder customerName(String customerName) {
            this.customerName = customerName;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder product(String product) {
            this.product = product;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}

enum ShopConfig {
    INSTANCE;

    private String shopName = "Мой магазин";
    private String serverAddress = "https://shop.ru";
    private boolean maintenance = false;

    public String getShopName() {
        return shopName;
    }

    public String getServerAddress() {
        return serverAddress;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }

    public void show() {
        System.out.println("Магазин: " + shopName);
        System.out.println("Сервер: " + serverAddress);
        System.out.println("Тех. работы: " + maintenance);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Factory Method ===");
        Payment payment = PaymentFactory.create("card");
        payment.pay(1500);
        Payment payment2 = PaymentFactory.create("sbp");
        payment2.pay(2000);

        System.out.println();
        System.out.println("=== Abstract Factory ===");
        UIFactory factory = new LightFactory();
        factory.createButton().render();
        factory.createTextField().render();

        factory = new DarkFactory();
        factory.createButton().render();
        factory.createTextField().render();

        System.out.println();
        System.out.println("=== Prototype ===");
        Product original = new Product("Ноутбук", 50000, "Электроника");
        Product copy = original.clone();
        copy.name = "Ноутбук Pro";
        copy.price = 70000;
        System.out.println("Оригинал: " + original.name + ", " + original.price);
        System.out.println("Копия: " + copy.name + ", " + copy.price);

        System.out.println();
        System.out.println("=== Builder ===");
        Order order = new Order.Builder()
                .customerName("Иван")
                .address("Москва")
                .product("Ноутбук")
                .quantity(2)
                .comment("Позвонить перед доставкой")
                .build();
        order.print();

        System.out.println();
        System.out.println("=== Singleton ===");
        ShopConfig config1 = ShopConfig.INSTANCE;
        ShopConfig config2 = ShopConfig.INSTANCE;
        config1.show();
        System.out.println("Один и тот же экземпляр: " + (config1 == config2));
    }
} 
