/**
 * 装饰器模式 (Decorator Pattern)
 *
 * 设计原则：
 * - 单一职责原则：每个装饰器只负责一个功能
 * - 开闭原则：通过装饰器扩展功能，不修改原有代码
 * - 组合优于继承：使用组合实现功能复用
 *
 * 适用场景：
 * 1. 需要动态地给对象添加职责
 * 2. 需要扩展一个类的功能或给一个类添加附加职责
 * 3. 通过使用继承扩展功能不现实
 * 4. 需要大量排列组合产生的不同功能
 * 示例：IO流装饰、GUI组件装饰、日志装饰、缓存装饰
 */

// 组件接口
interface Component {
    void operation();
}

// 具体组件
class ConcreteComponent implements Component {
    @Override
    public void operation() {
        System.out.println("ConcreteComponent: 基本功能");
    }
}

// 抽象装饰器
abstract class Decorator implements Component {
    protected Component component;

    public Decorator(Component component) {
        this.component = component;
    }

    @Override
    public void operation() {
        if (component != null) {
            component.operation();
        }
    }
}

// 具体装饰器A
class ConcreteDecoratorA extends Decorator {
    public ConcreteDecoratorA(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("ConcreteDecoratorA: 额外功能A - 前");
        super.operation();
        System.out.println("ConcreteDecoratorA: 额外功能A - 后");
    }
}

// 具体装饰器B
class ConcreteDecoratorB extends Decorator {
    public ConcreteDecoratorB(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("ConcreteDecoratorB: 额外功能B - 前");
        super.operation();
        System.out.println("ConcreteDecoratorB: 额外功能B - 后");
    }
}

// 更实用的例子：咖啡店
interface Coffee {
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "简单咖啡";
    }

    @Override
    public double getCost() {
        return 2.0;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription();
    }

    @Override
    public double getCost() {
        return coffee.getCost();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", 牛奶";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 0.5;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", 糖";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 0.2;
    }
}

class ChocolateDecorator extends CoffeeDecorator {
    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", 巧克力";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 1.0;
    }
}

// 使用示例
public class Decorator {
    public static void main(String[] args) {
        // 基础装饰器示例
        System.out.println("=== 基础装饰器示例 ===");
        Component component = new ConcreteComponent();
        component = new ConcreteDecoratorA(component);
        component = new ConcreteDecoratorB(component);
        component.operation();

        // 咖啡店示例
        System.out.println("\n=== 咖啡店示例 ===");
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new ChocolateDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        // 创建不同的组合
        System.out.println("\n=== 不同组合 ===");
        Coffee coffee2 = new SugarDecorator(
                        new ChocolateDecorator(
                        new MilkDecorator(
                        new SimpleCoffee())));
        System.out.println(coffee2.getDescription() + " $" + coffee2.getCost());
    }
}
