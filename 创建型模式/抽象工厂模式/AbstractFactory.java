/**
 * 抽象工厂模式 (Abstract Factory Pattern)
 *
 * 设计原则：
 * - 开闭原则：对扩展开放，对修改关闭
 * - 依赖倒置原则：依赖抽象
 * - 接口隔离原则：客户端只依赖需要的接口
 *
 * 适用场景：
 * 1. 需要创建一系列相关或相互依赖的对象
 * 2. 系统需要多个产品族，但只使用其中一个族
 * 3. 希望系统独立于产品的创建、组合和表示
 * 4. 强调一系列相关的产品对象一起使用
 * 5. 跨平台应用（不同UI风格的按钮、文本框等）
 */

// 抽象产品：按钮
interface Button {
    void render();
}

// 抽象产品：文本框
interface TextField {
    void render();
}

// Windows风格按钮
class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Windows Button rendered");
    }
}

// Windows风格文本框
class WindowsTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Windows TextField rendered");
    }
}

// Mac风格按钮
class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Mac Button rendered");
    }
}

// Mac风格文本框
class MacTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Mac TextField rendered");
    }
}

// 抽象工厂
public interface AbstractFactory {
    Button createButton();
    TextField createTextField();
}

// Windows工厂
class WindowsFactory implements AbstractFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public TextField createTextField() {
        return new WindowsTextField();
    }
}

// Mac工厂
class MacFactory implements AbstractFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public TextField createTextField() {
        return new MacTextField();
    }
}
