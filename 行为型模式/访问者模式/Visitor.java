/**
 * 访问者模式 (Visitor Pattern)
 *
 * 设计原则：
 * - - 单一职责原则：将操作从数据结构中分离
 * - 开闭原则：可以添加新的操作而不修改数据结构
 *
 * 适用场景：
 * 1. 对象结构稳定，但需要频繁添加新操作
 * 2. 需要对一个对象结构中的对象执行不同操作
 * 3. 对象结构包含多种类型的对象
 * 示例：编译器语法树遍历、文档结构处理、XML处理
 */

// 访问者接口
interface Visitor {
    void visit(Book book);
    void visit(Fruit fruit);
}

// 元素接口
interface Element {
    void accept(Visitor visitor);
}

// 具体元素：书
class Book implements Element {
    private int price;
    private String isbn;

    public Book(int price, String isbn) {
        this.price = price;
        this.isbn = isbn;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

// 具体元素：水果
class Fruit implements Element {
    private int pricePerKg;
    private int weight;

    public Fruit(int pricePerKg, int weight) {
        this.pricePerKg = pricePerKg;
        this.weight = weight;
    }

    public int getPricePerKg() {
        return pricePerKg;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

// 具体访问者：计算价格
class PriceVisitor implements Visitor {
    private int totalPrice = 0;

    @Override
    public void visit(Book book) {
        totalPrice += book.getPrice();
    }

    @Override
    public void visit(Fruit fruit) {
        totalPrice += fruit.getPricePerKg() * fruit.getWeight();
    }

    public int getTotalPrice() {
        return totalPrice;
    }
}

// 具体访问者：显示详情
class DetailsVisitor implements Visitor {
    @Override
    public void visit(Book book) {
        System.out.println("Book: 价格 = " + book.getPrice());
    }

    @Override
    public void visit(Fruit fruit) {
        System.out.println("Fruit: 价格 = " + fruit.getPricePerKg() +
                "/kg, 重量 = " + fruit.getWeight() + "kg");
    }
}

// 对象结构
class ShoppingCart {
    private List<Element> elements = new ArrayList<>();

    public void addElement(Element element) {
        elements.add(element);
    }

    public void accept(Visitor visitor) {
        for (Element element : elements) {
            element.accept(visitor);
        }
    }
}

// 使用示例
import java.util.ArrayList;
import java.util.List;

public class Visitor {
    public static void main(String[] args) {
        System.out.println("=== 访问者模式示例 ===");

        ShoppingCart cart = new ShoppingCart();
        cart.addElement(new Book(20, "1234"));
        cart.addElement(new Book(100, "5678"));
        cart.addElement(new Fruit(10, 2));
        cart.addElement(new Fruit(5, 5));

        System.out.println("显示购物车详情:");
        DetailsVisitor detailsVisitor = new DetailsVisitor();
        cart.accept(detailsVisitor);

        System.out.println("\n计算总价:");
        PriceVisitor priceVisitor = new PriceVisitor();
        cart.accept(priceVisitor);
        System.out.println("总价: " + priceVisitor.getTotalPrice());
    }
}
