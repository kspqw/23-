/**
 * 单例模式 (Singleton Pattern)
 *
 * 设计原则：
 * - 单一职责原则：一个类只负责创建和管理自己的唯一实例
 *
 * 适用场景：
 * 1. 需要确保一个类只有一个实例的情况
 * 2. 需要提供一个全局访问点
 * 3. 资源共享：如配置管理器、日志记录器、数据库连接池等
 * 4. 线程池、缓存、对话框等只需一个实例的对象
 *
 * 实现方式：
 * - 双重检查锁定（DCL）
 * - 静态内部类
 * - 枚举（推荐，最安全）
 */

// 方式1：双重检查锁定
public class Singleton1 {
    private static volatile Singleton1 instance;

    private Singleton1() {
        // 私有构造函数防止外部实例化
    }

    public static Singleton1 getInstance() {
        if (instance == null) {
            synchronized (Singleton1.class) {
                if (instance == null) {
                    instance = new Singleton1();
                }
            }
        }
        return instance;
    }

    public void doSomething() {
        System.out.println("Singleton1 is working");
    }
}

// 方式2：静态内部类（推荐）
public class Singleton2 {
    private Singleton2() {
        // 私有构造函数
    }

    // 静态内部类，利用类加载机制保证线程安全
    private static class SingletonHolder {
        private static final Singleton2 INSTANCE = new Singleton2();
    }

    public static Singleton2 getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void doSomething() {
        System.out.println("Singleton2 is working");
    }
}

// 方式3：枚举（最推荐）
public enum Singleton3 {
    INSTANCE;

    public void doSomething() {
        System.out.println("Singleton3 is working");
    }
}
