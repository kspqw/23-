/**
 * 迭代器模式 (Iterator Pattern)
 *
 * 设计原则：
 * - 单一职责原则：迭代器负责遍历，集合负责存储
 * - 开闭原则：可以添加新的迭代器实现
 *
 * 适用场景：
 * 1. 需要访问集合元素而不需要暴露其内部表示
 * 2. 需要为遍历不同的集合结构提供统一接口
 * 3. 需要支持多种遍历方式
 * 示例：集合遍历、文件系统遍历、数据库结果集
 */

// 迭代器接口
interface Iterator {
    boolean hasNext();
    Object next();
}

// 容器接口
interface Container {
    Iterator getIterator();
}

// 具体容器
class NameRepository implements Container {
    private String[] names = {"Robert", "John", "Julie", "Lora"};

    @Override
    public Iterator getIterator() {
        return new NameIterator();
    }

    // 具体迭代器
    private class NameIterator implements Iterator {
        int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public Object next() {
            if (hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}

// 使用示例
public class Iterator {
    public static void main(String[] args) {
        System.out.println("=== 基础迭代器示例 ===");
        NameRepository namesRepository = new NameRepository();

        Iterator iter = namesRepository.getIterator();
        while (iter.hasNext()) {
            String name = (String) iter.next();
            System.out.println("Name: " + name);
        }
    }
}
