/**
 * 原型模式 (Prototype Pattern)
 *
 * 设计原则：
 * - 开闭原则：通过克隆创建对象，避免硬编码
 * - 依赖倒置原则：依赖抽象原型接口
 *
 * 适用场景：
 * 1. 创建新对象成本较高（如需要大量计算或数据库查询）
 * 2. 对象的初始化需要很多资源
 * 3. 希望通过复制现有对象创建新对象
 * 4. 系统需要独立于其产品创建、组合和表示
 * 5. 需要避免使用子类来创建对象
 * 示例：文档编辑器、图形复制、游戏对象克隆
 */

import java.util.ArrayList;
import java.util.List;

// 原型接口
interface Prototype extends Cloneable {
    Prototype clone();
}

// 具体原型类：文档
class Document implements Prototype {
    private String title;
    private List<String> content;
    private String author;

    public Document(String title, String author) {
        this.title = title;
        this.author = author;
        this.content = new ArrayList<>();
    }

    public void addLine(String line) {
        content.add(line);
    }

    @Override
    public Prototype clone() {
        // 深拷贝
        Document cloned = new Document(this.title, this.author);
        cloned.content = new ArrayList<>(this.content);
        return cloned;
    }

    @Override
    public String toString() {
        return "Document{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", content=" + content +
                '}';
    }
}

// 原型管理器
class PrototypeManager {
    private static final Map<String, Prototype> prototypes = new HashMap<>();

    public static void registerPrototype(String key, Prototype prototype) {
        prototypes.put(key, prototype);
    }

    public static Prototype create(String key) {
        Prototype prototype = prototypes.get(key);
        if (prototype == null) {
            throw new RuntimeException("Prototype not found: " + key);
        }
        return prototype.clone();
    }
}

import java.util.HashMap;
import java.util.Map;

// 使用示例
public class Prototype {
    public static void main(String[] args) {
        // 创建并注册原型
        Document originalDoc = new Document("Template", "System");
        originalDoc.addLine("Header");
        originalDoc.addLine("Content placeholder");

        PrototypeManager.registerPrototype("template", originalDoc);

        // 通过原型创建新文档
        Document doc1 = (Document) PrototypeManager.create("template");
        doc1.addLine("Custom line 1");

        Document doc2 = (Document) PrototypeManager.create("template");
        doc2.addLine("Custom line 2");

        System.out.println("Original: " + originalDoc);
        System.out.println("Doc1: " + doc1);
        System.out.println("Doc2: " + doc2);
    }
}
