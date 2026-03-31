/**
 * 工厂方法模式 (Factory Method Pattern)
 *
 * 设计原则：
 * - 开闭原则：对扩展开放，对修改关闭
 * - 依赖倒置原则：依赖抽象而不是具体
 * - 里氏替换原则：子类可以替换父类
 *
 * 适用场景：
 * 1. 无法预知对象确切类别及其依赖关系时
 * 2. 希望通过扩展子类来创建对象，而不是直接实例化
 * 3. 将创建逻辑与使用逻辑分离
 * 4. 需要解耦客户端和具体产品类
 * 5. 系统需要扩展时，不需要修改现有代码
 */

// 产品接口
interface Product {
    void use();
}

// 具体产品A
class ConcreteProductA implements Product {
    @Override
    public void use() {
        System.out.println("Using ConcreteProductA");
    }
}

// 具体产品B
class ConcreteProductB implements Product {
    @Override
    public void use() {
        System.out.println("Using ConcreteProductB");
    }
}

// 抽象工厂接口
public interface IFactory {
    Product createProduct();
}

// 具体工厂A
class ConcreteFactoryA implements IFactory {
    @Override
    public Product createProduct() {
        return new ConcreteProductA();
    }
}

// 具体工厂B
class ConcreteFactoryB implements IFactory {
    @Override
    public Product createProduct() {
        return new ConcreteProductB();
    }
}
