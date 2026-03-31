/**
 * 建造者模式 (Builder Pattern)
 *
 * 设计原则：
 * - 单一职责原则：构建逻辑与表示逻辑分离
 * - 开闭原则：易于扩展新的构建方式
 *
 * 适用场景：
 * 1. 构建复杂对象，包含多个组成部分
 * 2. 需要不同的构建步骤和顺序
 * 3. 构建过程与表示分离
 * 4. 相同的构建过程可以创建不同的表示
 * 5. 构建过程需要精细控制
 * 示例：SQL查询构建器、文档生成器、UI构建器
 */

// 产品类
class Computer {
    private String cpu;
    private String ram;
    private String storage;
    private String gpu;
    private String os;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.os = builder.os;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", gpu='" + gpu + '\'' +
                ", os='" + os + '\'' +
                '}';
    }

    // 建造者类
    public static class Builder {
        private String cpu;
        private String ram;
        private String storage;
        private String gpu;
        private String os;

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder os(String os) {
            this.os = os;
            return this;
        }

        public Computer build() {
            // 可以在这里进行参数验证
            if (cpu == null || ram == null) {
                throw new IllegalStateException("CPU and RAM are required");
            }
            return new Computer(this);
        }
    }
}

// 使用示例
public class Builder {
    public static void main(String[] args) {
        // 构建高性能电脑
        Computer gamingPC = new Computer.Builder()
                .cpu("Intel Core i9")
                .ram("32GB DDR5")
                .storage("1TB NVMe SSD")
                .gpu("NVIDIA RTX 4090")
                .os("Windows 11")
                .build();

        System.out.println("Gaming PC: " + gamingPC);

        // 构建办公电脑（简化配置）
        Computer officePC = new Computer.Builder()
                .cpu("Intel Core i5")
                .ram("16GB DDR4")
                .storage("512GB SSD")
                .build();

        System.out.println("Office PC: " + officePC);
    }
}
