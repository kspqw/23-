/**
 * 代理模式 (Proxy Pattern)
 *
 * 设计原则：
 * - 单一职责原则：代理只负责控制访问
 * - 开闭原则：可以添加不同类型的代理
 *
 * 适用场景：
 * 1. 需要控制对对象的访问
 * 2. 需要延迟初始化对象
 * 3. 需要在访问对象时执行额外操作（日志、权限检查）
 * 4. 需要远程访问对象
 * 5. 需要实现智能引用
 * 示例：远程代理、虚拟代理、保护代理、智能引用代理
 */

// 主题接口
interface Subject {
    void request();
    String getDetails();
}

// 真实主题
class RealSubject implements Subject {
    private String details;

    public RealSubject() {
        // 模拟耗时的初始化
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.details = "真实对象的数据";
        System.out.println("RealSubject: 初始化完成");
    }

    @Override
    public void request() {
        System.out.println("RealSubject: 处理请求");
    }

    @Override
    public String getDetails() {
        return details;
    }
}

// 代理类
class ProxySubject implements Subject {
    private RealSubject realSubject;
    private boolean initialized = false;

    @Override
    public void request() {
        // 延迟初始化（虚拟代理）
        if (!initialized) {
            realSubject = new RealSubject();
            initialized = true;
        }
        // 添加额外的控制逻辑（保护代理）
        System.out.println("ProxySubject: 请求前检查");
        realSubject.request();
        System.out.println("ProxySubject: 请求后处理");
    }

    @Override
    public String getDetails() {
        if (!initialized) {
            realSubject = new RealSubject();
            initialized = true;
        }
        return realSubject.getDetails();
    }
}

// 更实用的例子：图片代理
interface Image {
    void display();
}

class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadImageFromDisk();
    }

    private void loadImageFromDisk() {
        System.out.println("Loading " + filename + " from disk");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}

// 使用示例
public class Proxy {
    public static void main(String[] args) {
        System.out.println("=== 基础代理示例 ===");
        Subject subject = new ProxySubject();
        subject.request();
        System.out.println("Details: " + subject.getDetails());

        System.out.println("\n=== 图片代理示例（延迟加载）===");
        Image image1 = new ProxyImage("HiRes_10MB.jpg");
        Image image2 = new ProxyImage("HiRes_20MB.jpg");

        // 图片还未加载
        image1.display();
        image1.display();  // 第二次显示不会重新加载
        image2.display();
    }
}
