// 工厂方法模式测试
public class FactoryMethodTest {
    public static void main(String[] args) {
        // 使用工厂A创建产品A
        IFactory factoryA = new ConcreteFactoryA();
        Product productA = factoryA.createProduct();
        productA.use();

        // 使用工厂B创建产品B
        IFactory factoryB = new ConcreteFactoryB();
        Product productB = factoryB.createProduct();
        productB.use();

        // 扩展：添加新的产品和工厂无需修改现有代码
    }
}
