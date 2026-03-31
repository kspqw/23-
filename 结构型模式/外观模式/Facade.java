/**
 * 外观模式 (Facade Pattern)
 *
 * 设计原则：
 * - 迪米特法则（最少知识原则）：减少对象间的交互
 * - 单一职责原则：外观类负责协调子系统
 *
 * 适用场景：
 * 1. 需要简化复杂子系统的接口
 * 2. 需要构建层次结构的系统
 * 3. 客户端与多个子系统之间存在大量依赖
 * 4. 需要解耦客户端与子系统
 * 示例：API网关、数据库连接、复杂业务流程封装
 */

// 子系统组件A
class SubSystemA {
    public void operationA() {
        System.out.println("SubSystemA: 执行操作A");
    }

    public void operationA1() {
        System.out.println("SubSystemA: 执行操作A1");
    }
}

// 子系统组件B
class SubSystemB {
    public void operationB() {
        System.out.println("SubSystemB: 执行操作B");
    }

    public void operationB1() {
        System.out.println("SubSystemB: 执行操作B1");
    }
}

// 子系统组件C
class SubSystemC {
    public void operationC() {
        System.out.println("SubSystemC: 执行操作C");
    }

    public void operationC1() {
        System.out.println("SubSystemC: 执行操作C1");
    }
}

// 外观类
public class Facade {
    private SubSystemA subSystemA;
    private SubSystemB subSystemB;
    private SubSystemC subSystemC;

    public Facade() {
        this.subSystemA = new SubSystemA();
        this.subSystemB = new SubSystemB();
        this.subSystemC = new SubSystemC();
    }

    // 提供简化的接口
    public void operation() {
        System.out.println("Facade: 协调子系统操作");
        subSystemA.operationA();
        subSystemB.operationB();
        subSystemC.operationC();
    }

    // 另一个简化接口
    public void complexOperation() {
        System.out.println("Facade: 协调复杂操作");
        subSystemA.operationA1();
        subSystemB.operationB();
        subSystemC.operationC1();
    }

    public static void main(String[] args) {
        System.out.println("=== 不使用外观模式 ===");
        SubSystemA a = new SubSystemA();
        SubSystemB b = new SubSystemB();
        SubSystemC c = new SubSystemC();

        // 客户端需要了解所有子系统
        a.operationA();
        b.operationB();
        c.operationC();

        System.out.println("\n=== 使用外观模式 ===");
        Facade facade = new Facade();
        // 客户端只需要调用外观类
        facade.operation();
        facade.complexOperation();
    }
}

// 实际例子：计算机启动
class CPU {
    public void freeze() {
        System.out.println("CPU: 冻结");
    }

    public void jump(long position) {
        System.out.println("CPU: 跳转到 " + position);
    }

    public void execute() {
        System.out.println("CPU: 执行");
    }
}

class Memory {
    public void load(long position, byte[] data) {
        System.out.println("Memory: 加载数据到 " + position);
    }
}

class HardDrive {
    public byte[] read(long lba, int size) {
        System.out.println("HardDrive: 读取扇区 " + lba);
        return new byte[size];
    }
}

class ComputerFacade {
    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;

    public ComputerFacade() {
        this.cpu = new CPU();
        this.memory = new Memory();
        this.hardDrive = new HardDrive();
    }

    public void start() {
        System.out.println("=== 计算机启动 ===");
        cpu.freeze();
        memory.load(0, hardDrive.read(0, 1024));
        cpu.jump(0);
        cpu.execute();
        System.out.println("=== 启动完成 ===");
    }
}
