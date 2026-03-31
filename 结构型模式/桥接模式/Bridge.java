/**
 * 桥接模式 (Bridge Pattern)
 *
 * 设计原则：
 * - 单一职责原则：将抽象和实现分离
 * - 开闭原则：可以独立扩展抽象层次和实现层次
 * - 组合优于继承
 *
 * 适用场景：
 * 1. 需要在抽象和实现之间增加灵活性
 * 2. 需要避免类继承层次的爆炸
 * 3. 抽象和实现可以独立变化
 * 4. 需要在运行时切换实现
 * 示例：跨平台应用、不同持久化方案、多种日志实现
 */

// 实现接口
interface DrawingAPI {
    void drawCircle(double x, double y, double radius);
    void drawSquare(double x, double y, double side);
}

// 具体实现1
class DrawingAPI1 implements DrawingAPI {
    @Override
    public void drawCircle(double x, double y, double radius) {
        System.out.printf("API1: 画圆形 - 中心(%.1f, %.1f), 半径%.1f%n", x, y, radius);
    }

    @Override
    public void drawSquare(double x, double y, double side) {
        System.out.printf("API1: 画方形 - 左上(%.1f, %.1f), 边长%.1f%n", x, y, side);
    }
}

// 具体实现2
class DrawingAPI2 implements DrawingAPI {
    @Override
    public void drawCircle(double x, double y, double radius) {
        System.out.printf("API2::drawCircle(%.1f, %.1f, %.1f)%n", x, y, radius);
    }

    @Override
    public void drawSquare(double x, double y, double side) {
        System.out.printf("API2::drawSquare(%.1f, %.1f, %.1f)%n", x, y, side);
    }
}

// 抽象类
abstract class Shape {
    protected DrawingAPI drawingAPI;

    protected Shape(DrawingAPI drawingAPI) {
        this.drawingAPI = drawingAPI;
    }

    public abstract void draw();
}

// 扩展抽象1：圆形
class CircleShape extends Shape {
    private double x, y, radius;

    public CircleShape(double x, double y, double radius, DrawingAPI drawingAPI) {
        super(drawingAPI);
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void draw() {
        drawingAPI.drawCircle(x, y, radius);
    }
}

// 扩展抽象2：方形
class SquareShape extends Shape {
    private double x, y, side;

    public SquareShape(double x, double y, double side, DrawingAPI drawingAPI) {
        super(drawingAPI);
        this.x = x;
        this.y = y;
        this.side = side;
    }

    @Override
    public void draw() {
        drawingAPI.drawSquare(x, y, side);
    }
}

// 使用示例
public class Bridge {
    public static void main(String[] args) {
        System.out.println("=== 桥接模式示例 ===");

        Shape[] shapes = {
            new CircleShape(1, 2, 3, new DrawingAPI1()),
            new CircleShape(5, 7, 11, new DrawingAPI2()),
            new SquareShape(1, 2, 5, new DrawingAPI1()),
            new SquareShape(5, 7, 10, new DrawingAPI2())
        };

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}

// 实际例子：消息发送
interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("通过邮件发送: " + message);
    }
}

class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("通过短信发送: " + message);
    }
}

class PushSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("通过推送发送: " + message);
    }
}

abstract class Message {
    protected MessageSender sender;

    protected Message(MessageSender sender) {
        this.sender = sender;
    }

    public abstract void send();
}

class TextMessage extends Message {
    private String content;

    public TextMessage(String content, MessageSender sender) {
        super(sender);
        this.content = content;
    }

    @Override
    public void send() {
        sender.send("文本消息: " + content);
    }
}

class UrgentMessage extends Message {
    private String content;

    public UrgentMessage(String content, MessageSender sender) {
        super(sender);
        this.content = content;
    }

    @Override
    public void send() {
        sender.send("【紧急】" + content);
    }
}
