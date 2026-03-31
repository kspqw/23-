/**
 * 中介者模式 (Mediator Pattern)
 *
 * 设计原则：
 * - 迪米特法则：减少对象间的耦合
 * - 单一职责原则：中介者负责协调
 *
 * 适用场景：
 * 1. 对象间存在复杂的网状依赖关系
 * 2. 需要将对象间的交互集中管理
 * 3. 希望降低对象间的耦合度
 * 4. 需要在多个对象间建立统一的通信协议
 * 示例：聊天室、GUI组件交互、交通控制系统
 */

// 中介者接口
interface Mediator {
    void sendMessage(User user, String message);
    void addUser(User user);
}

// 抽象同事类
abstract class User {
    protected Mediator mediator;
    protected String name;

    public User(Mediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
        mediator.addUser(this);
    }

    public abstract void send(String message);
    public abstract void receive(String message);
}

// 具体同事类
class ChatUser extends User {
    public ChatUser(Mediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void send(String message) {
        System.out.println(name + " 发送消息: " + message);
        mediator.sendMessage(this, message);
    }

    @Override
    public void receive(String message) {
        System.out.println(name + " 收到消息: " + message);
    }
}

// 具体中介者
class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();

    @Override
    public void sendMessage(User user, String message) {
        for (User u : users) {
            if (u != user) {
                u.receive(message);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }
}

// 更实用的例子：智能家居
interface HomeMediator {
    void onEvent(String source, String event);
}

abstract class SmartDevice {
    protected HomeMediator mediator;
    protected String name;

    public SmartDevice(HomeMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public abstract void performAction(String action);
}

class Light extends SmartDevice {
    private boolean isOn = false;

    public Light(HomeMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void performAction(String action) {
        if ("turnOn".equals(action)) {
            isOn = true;
            System.out.println(name + " 灯开了");
            mediator.onEvent(name, "lightOn");
        } else if ("turnOff".equals(action)) {
            isOn = false;
            System.out.println(name + " 灯关了");
            mediator.onEvent(name, "lightOff");
        }
    }
}

class AirConditioner extends SmartDevice {
    private int temperature = 25;

    public AirConditioner(HomeMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void performAction(String action) {
        if ("turnOn".equals(action)) {
            System.out.println(name + " 空调开了，温度: " + temperature + "°C");
        } else if ("turnOff".equals(action)) {
            System.out.println(name + " 空调关了");
        } else if ("setTemp".equals(action)) {
            System.out.println(name + " 空调温度设为: " + temperature + "°C");
        }
    }
}

class SmartHomeMediator implements HomeMediator {
    private Map<String, SmartDevice> devices = new HashMap<>();

    public void addDevice(SmartDevice device) {
        devices.put(device.name, device);
    }

    @Override
    public void onEvent(String source, String event) {
        System.out.println("中介者处理事件: " + source + " - " + event);

        // 自动化规则
        if ("lightOn".equals(event)) {
            // 开灯时自动开空调
            devices.get("空调").performAction("turnOn");
        } else if ("lightOff".equals(event)) {
            // 关灯时自动关空调
            devices.get("空调").performAction("turnOff");
        }
    }
}

// 使用示例
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mediator {
    public static void main(String[] args) {
        System.out.println("=== 聊天室示例 ===");
        Mediator chatRoom = new ChatRoom();

        User user1 = new ChatUser(chatRoom, "张三");
        User user2 = new ChatUser(chatRoom, "李四");
        User user3 = new ChatUser(chatRoom, "王五");

        user1.send("大家好！");
        System.out.println();
        user2.send("你好！");
        System.out.println();
        user3.send("欢迎来到聊天室！");

        System.out.println("\n=== 智能家居示例 ===");
        SmartHomeMediator homeMediator = new SmartHomeMediator();

        SmartDevice livingRoomLight = new Light(homeMediator, "客厅灯");
        SmartDevice airConditioner = new AirConditioner(homeMediator, "空调");

        homeMediator.addDevice(livingRoomLight);
        homeMediator.addDevice(airConditioner);

        System.out.println("打开客厅灯:");
        livingRoomLight.performAction("turnOn");

        System.out.println("\n关闭客厅灯:");
        livingRoomLight.performAction("turnOff");
    }
}
