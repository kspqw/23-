/**
 * 责任链模式 (Chain of Responsibility Pattern)
 *
 * 设计原则：
 * - 单一职责原则：每个处理者只负责自己能处理的请求
 * - 开闭原则：可以方便地添加新的处理者
 *
 * 适用场景：
 * 1. 多个对象可以处理请求，但由哪个对象处理不确定
 * 2. 希望在不指定接收者的情况下提交请求
 * 3. 处理请求的对象集合需要动态指定
 * 4. 需要按指定顺序处理请求
 * 示例：异常处理、请求过滤器、审批流程、日志处理
 */

// 处理者接口
abstract class Handler {
    protected Handler nextHandler;

    public Handler setNext(Handler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public abstract void handleRequest(String request);
}

// 具体处理者1：处理数字
class NumberHandler extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.matches("\\d+")) {
            System.out.println("数字处理者: " + request);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

// 具体处理者2：处理字母
class LetterHandler extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.matches("[a-zA-Z]+")) {
            System.out.println("字母处理者: " + request);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

// 具体处理者3：默认处理者
class DefaultHandler extends Handler {
    @Override
    public void handleRequest(String request) {
        System.out.println("默认处理者: " + request);
    }
}

// 更实用的例子：请假审批
abstract class LeaveHandler {
    protected LeaveHandler nextHandler;
    protected String handlerName;

    public LeaveHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public LeaveHandler setNext(LeaveHandler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public abstract void handle(int days);
}

class TeamLeaderHandler extends LeaveHandler {
    public TeamLeaderHandler() {
        super("组长");
    }

    @Override
    public void handle(int days) {
        if (days <= 1) {
            System.out.println(handlerName + "批准了" + days + "天假期");
        } else if (nextHandler != null) {
            nextHandler.handle(days);
        }
    }
}

class ManagerHandler extends LeaveHandler {
    public ManagerHandler() {
        super("经理");
    }

    @Override
    public void handle(int days) {
        if (days <= 3) {
            System.out.println(handlerName + "批准了" + days + "天假期");
        } else if (nextHandler != null) {
            nextHandler.handle(days);
        }
    }
}

class DirectorHandler extends LeaveHandler {
    public DirectorHandler() {
        super("总监");
    }

    @Override
    public void handle(int days) {
        if (days <= 7) {
            System.out.println(handlerName + "批准了" + days + "天假期");
        } else {
            System.out.println("假期天数过长，需要上级批准");
        }
    }
}

// 使用示例
public class ChainOfResponsibility {
    public static void main(String[] args) {
        System.out.println("=== 基础责任链示例 ===");
        Handler numberHandler = new NumberHandler();
        Handler letterHandler = new LetterHandler();
        Handler defaultHandler = new DefaultHandler();

        numberHandler.setNext(letterHandler).setNext(defaultHandler);

        numberHandler.handleRequest("123");
        numberHandler.handleRequest("abc");
        numberHandler.handleRequest("!@#");

        System.out.println("\n=== 请假审批示例 ===");
        LeaveHandler teamLeader = new TeamLeaderHandler();
        LeaveHandler manager = new ManagerHandler();
        LeaveHandler director = new DirectorHandler();

        teamLeader.setNext(manager).setNext(director);

        System.out.println("申请1天假期:");
        teamLeader.handle(1);

        System.out.println("\n申请3天假期:");
        teamLeader.handle(3);

        System.out.println("\n申请5天假期:");
        teamLeader.handle(5);

        System.out.println("\n申请10天假期:");
        teamLeader.handle(10);
    }
}
