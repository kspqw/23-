/**
 * 状态模式 (State Pattern)
 *
 * 设计原则：
 * - 单一职责原则：每个状态类只负责自己的行为
 * - 开闭原则：可以添加新的状态
 * - 单一职责原则：将状态相关行为委托给状态对象
 *
 * 适用场景：
 * 1. 对象的行为依赖于其状态
 * 2. 状态包含大量条件判断
 * 3. 需要在运行时改变对象行为
 * 4. 状态转换规则复杂
 * 示例：订单状态、游戏角色状态、工作流、媒体播放器
 */

// 状态接口
interface State {
    void handleRequest(Context context);
}

// 具体状态1
class StateA implements State {
    @Override
    public void handleRequest(Context context) {
        System.out.println("状态A处理请求");
        context.setState(new StateB());  // 状态转换
    }
}

// 具体状态2
class StateB implements State {
    @Override
    public void handleRequest(Context context) {
        System.out.println("状态B处理请求");
        context.setState(new StateA());  // 状态转换
    }
}

// 上下文类
class Context {
    private State state;

    public Context() {
        this.state = new StateA();  // 初始状态
    }

    public void setState(State state) {
        this.state = state;
    }

    public void request() {
        state.handleRequest(this);
    }
}

// 更实用的例子：自动售货机
interface VendingState {
    void insertCoin(VendingMachine machine);
    void ejectCoin(VendingMachine machine);
    void pressButton(VendingMachine machine);
    void dispense(VendingMachine machine);
}

class NoCoinState implements VendingState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("硬币已投入");
        machine machine.setState(new HasCoinState());
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("没有硬币可以退回");
    }

    @Override
    public void pressButton(VendingMachine machine) {
        System.out.println("请先投币");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("请先投币");
    }
}

class HasCoinState implements VendingState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("已经有一个硬币");
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("硬币已退回");
        machine.setState(new NoCoinState());
    }

    @Override
    public void pressButton(VendingMachine machine) {
        System.out.println("按钮已按下，准备出货");
        machine.setState(new DispensingState());
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("还没有按下按钮");
    }
}

class DispensingState implements VendingState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("正在出货中，请稍后");
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("已经出货，无法退币");
    }

    @Override
    public void pressButton(VendingMachine machine) {
        System.out.println("已经出货");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("商品已售出");
        machine.setState(new NoCoinState());
    }
}

class VendingMachine {
    private VendingState state;
    private int count;

    public VendingMachine(int count) {
        this.count = count;
        this.state = new NoCoinState();
    }

    public void setState(VendingState state) {
        this.state = state;
    }

    public void insertCoin() {
        state.insertCoin(this);
    }

    public void ejectCoin() {
        state.ejectCoin(this);
    }

    public void pressButton() {
        state.pressButton(this);
    }

    public void dispense() {
        state.dispense(this);
    }
}

// 更实用的例子：订单状态
interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void deliver(Order order);
    void cancel(Order order);
}

class NewOrderState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("订单已支付");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("请先支付订单");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("请先支付订单");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("订单已取消");
        order.setState(new CancelledState());
    }
}

class PaidState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("订单已支付");
    }

    @Override
    public void ship(Order order) {
        System.out.println("订单已发货");
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("请先发货");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("订单已退款");
        order.setState(new CancelledState());
    }
}

class ShippedState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("订单已支付");
    }

    @Override
    public void ship(Order order) {
        System.out.println("订单已发货");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("订单已送达");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("已发货，无法取消");
    }
}

class DeliveredState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("订单已支付");
    }

    @Override
    public void ship(Order order) {
        System.out.println("订单已发货");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("订单已送达");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("订单已完成，无法取消");
    }
}

class CancelledState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("订单已取消，无法支付");
    }

    @Override
    public void ship(Order order) {
        System.out.println("订单已取消，无法发货");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("订单已取消，无法送达");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("订单已取消");
    }
}

class Order {
    private OrderState state;
    private String orderNumber;

    public Order(String orderNumber) {
        this.orderNumber = orderNumber;
        this.state = new NewOrderState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void pay() {
        System.out.println("订单 " + orderNumber + ": ");
        state.pay(this);
    }

    public void ship() {
        System.out.println("订单 " + orderNumber + ": ");
        state.ship(this);
    }

    public void deliver() {
        System.out.println("订单 " + orderNumber + ": ");
        state.deliver(this);
    }

    public void cancel() {
        System.out.println("订单 " + orderNumber + ": ");
        state.cancel(this);
    }
}

// 使用示例
public class State {
    public static void main(String[] args) {
        System.out.println("=== 基础状态模式示例 ===");
        Context context = new Context();

        context.request();  // A -> B
        context.request();  // B -> A
        context.request();  // A -> B

        System.out.println("\n=== 自动售货机示例 ===");
        VendingMachine vendingMachine = new VendingMachine(10);

        vendingMachine.insertCoin();
        vendingMachine.ejectCoin();
        vendingMachine.insertCoin();
        vendingMachine.pressButton();
        vendingMachine.dispense();

        System.out.println("\n=== 订单状态示例 ===");
        Order order = new Order("ORD-001");

        order.pay();
        order.ship();
        order.deliver();
        order.cancel();

        System.out.println();
        Order order2 = new Order("ORD-002");

        order2.cancel();
        order2.pay();
    }
}
