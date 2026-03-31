/**
 * 组合模式 (Composite Pattern)
 *
 * 设计原则：
 * - 单一职责原则：统一管理单个对象和组合对象
 * - 开闭原则：可以方便地添加新的组件类型
 *
 * 适用场景：
 * 1. 需要表示对象的部分-整体层次结构
 * 2. 希望用户忽略组合对象与单个对象的不同
 * 3. 处理树形结构数据
 * 4. 需要统一处理单个对象和组合对象
 * 示例：文件系统、GUI组件树、组织结构、菜单系统
 */

// 组件接口
interface Component {
    void operation();
    void add(Component component);
    void remove(Component component);
    Component getChild(int i);
}

// 叶子节点
class Leaf implements Component {
    private String name;

    public Leaf(String name) {
        this.name = name;
    }

    @Override
    public void operation() {
        System.out.println("Leaf " + name + ": 执行操作");
");
    }

    @Override
    public void add(Component component) {
        throw new UnsupportedOperationException("叶子节点不能添加子节点");
    }

    @Override
    public void remove(Component component) {
        throw new UnsupportedOperationException("叶子节点不能移除子节点");
    }

    @Override
    public Component getChild(int i) {
        throw new UnsupportedOperationException("叶子节点没有子节点");
    }
}

// 组合节点
class Composite implements Component {
    private String name;
    private List<Component> children = new ArrayList<>();

    public Composite(String name) {
        this.name = name;
    }

    @Override
    public void operation() {
        System.out.println("Composite " + name + ": 执行操作");
        for (Component child : children) {
            child.operation();
        }
    }

    @Override
    public void add(Component component) {
        children.add(component);
    }

    @Override
    public void remove(Component component) {
        children.remove(component);
    }

    @Override
    public Component getChild(int i) {
        return children.get(i);
    }
}

// 实际例子：文件系统
import java.util.ArrayList;
import java.util.List;

abstract class FileSystemNode {
    protected String name;

    public FileSystemNode(String name) {
        this.name = name;
    }

    public abstract void display(String indent);
}

class File extends FileSystemNode {
    private long size;

    public File(String name, long size) {
        super(name);
        this.size = size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + name + " (" + size + " bytes)");
    }
}

class Directory extends FileSystemNode {
    private List<FileSystemNode> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemNode node) {
        children.add(node);
    }

    public void remove(FileSystemNode node) {
        children.remove(node);
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + name + "/");
        for (FileSystemNode child : children) {
            child.display(indent + "  ");
        }
    }

    public long getTotalSize() {
        long total = 0;
        for (FileSystemNode child : children) {
            if (child instanceof File) {
                total += ((File) child).size;
            } else if (child instanceof Directory) {
                total += ((Directory) child).getTotalSize();
            }
        }
        return total;
    }
}

// 使用示例
public class Composite {
    public static void main(String[] args) {
        System.out.println("=== 基础组合模式示例 ===");
        Component root = new Composite("Root");
        Component leaf1 = new Leaf("Leaf 1");
        Component leaf2 = new Leaf("Leaf 2");

        Composite composite1 = new Composite("Composite 1");
        composite1.add(new Leaf("Leaf 3"));
        composite1.add(new Leaf("Leaf 4"));

        root.add(leaf1);
        root.add(composite1);
        root.add(leaf2);

        root.operation();

        System.out.println("\n=== 文件系统示例 ===");
        Directory rootDir = new Directory("root");
        Directory homeDir = new Directory("home");
        Directory usrDir = new Directory("usr");

        rootDir.add(homeDir);
        rootDir.add(usrDir);

        homeDir.add(new File("document.txt", 1024));
        homeDir.add(new File("photo.jpg", 2048));

        Directory binDir = new Directory("bin");
        binDir.add(new File("ls", 10240));
        binDir.add(new File("grep", 8192));
        usrDir.add(binDir);

        rootDir.display("");
        System.out.println("\nTotal size: " + rootDir.getTotalSize() + " bytes");
    }
}
