/**
 * 模板方法模式 (Template Method Pattern)
 *
 * 设计原则：
 * - 开闭原则：通过重写扩展行为
 * - 单一职责原则：父类定义骨架，子类实现细节
 * - 里氏替换原则：子类可以替换父类
 *
 * 适用场景：
 * 1. 算法有不变的部分和可变的部分
 * 2. 需要控制子类的扩展点
 * 3. 多个类有公共行为，只是细节不同
 * 4. 避免代码重复，提取公共逻辑
 * 示例：数据处理流程、Servlet生命周期、JDBC操作、算法框架
 */

// 抽象类定义模板
abstract class DataProcessor {
    // 模板方法：定义算法骨架
    public final void process() {
        loadData();
        if (validateData()) {
            transformData();
            saveData();
        } else {
            System.out.println("数据验证失败，跳过处理");
        }
    }

    // 抽象方法：由子类实现
    protected abstract void loadData();
    protected abstract void transformData();
    protected abstract void saveData();

    // 钩子方法：子类可以选择性重写
    protected boolean validateData() {
        return true;
    }
}

// 具体实现1：CSV处理器
class CsvDataProcessor extends DataProcessor {
    @Override
    protected void loadData() {
        System.out.println("CSV: 加载数据");
    }

    @Override
    protected void transformData() {
        System.out.println("CSV: 转换数据格式");
    }

    @Override
    protected void saveData() {
        System.out.println("CSV: 保存到数据库");
    }
}

// 具体实现2：JSON处理器
class JsonDataProcessor extends DataProcessor {
    @Override
    protected void loadData() {
        System.out.println("JSON: 加载数据");
    }

    @Override
    protected void transformData() {
        System.out.println("JSON: 解析JSON结构");
    }

    @Override
    protected void saveData() {
        System.out.println("JSON: 保存到数据库");
    }
}

// 具体实现3：XML处理器（重写验证）
class XmlDataProcessor extends DataProcessor {
    @Override
    protected void loadData() {
        System.out.println("XML: 加载数据");
    }

    @Override
    protected void transformData() {
        System.out.println("XML: 解析XML文档");
    }

    @Override
    protected void saveData() {
        System.out.println("XML: 保存到数据库");
    }

    @Override
    protected boolean validateData() {
        System.out.println("XML: 执行XML模式验证");
        return true;
    }
}

// 更实用的例子：咖啡因饮料
abstract class CaffeineBeverage {
    // 模板方法
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    // 原语操作
    protected abstract void brew();
    protected abstract void addCondiments();

    // 具体操作
    protected void boilWater() {
        System.out.println("烧开水");
    }

    protected void pourInCup() {
        System.out.println("倒入杯子");
    }

    // 钩子方法
    protected boolean customerWantsCondiments() {
        return true;
    }
}

class Coffee extends CaffeineBeverage {
    @Override
    protected void brew() {
        System.out.println("冲泡咖啡");
    }

    @Override
    protected void addCondiments() {
        System.out.println("加入糖和牛奶");
    }

    @Override
    protected boolean customerWantsCondiments() {
        // 可以询问用户是否需要调料
        return true;
    }
}

class Tea extends CaffeineBeverage {
    @Override
    protected void brew() {
        System.out.println("泡茶");
    }

    @Override
    protected void addCondiments() {
        System.out.println("加入柠檬");
    }
}

// 使用示例
public class TemplateMethod {
    public static void main(String[] args) {
        System.out.println("=== 数据处理示例 ===");
        DataProcessor csvProcessor = new CsvDataProcessor();
        csvProcessor.process();

        System.out.println();
        DataProcessor jsonProcessor = new JsonDataProcessor();
        jsonProcessor.process();

        System.out.println();
        DataProcessor xmlProcessor = new XmlDataProcessor();
        xmlProcessor.process();

        System.out.println("\n=== 咖啡因饮料示例 ===");
        System.out.println("制作咖啡:");
        CaffeineBeverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("\n制作茶:");
        CaffeineBeverage tea = new Tea();
        tea.prepareRecipe();
    }
}
