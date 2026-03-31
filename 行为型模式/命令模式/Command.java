/**
 * 命令模式 (Command Pattern)
 *
 * 设计原则：
 * - 单一职责原则：命令封装请求
 * - 开闭原则：可以添加新命令
 * - 依赖倒置原则：依赖命令接口
 *
 * 适用场景：
 * 1. 需要将请求调用者和请求接收者解耦
 * 2. 需要在不同的时间执行请求
 * 3. 需要支持撤销和重做操作
 * 4. 需要支持事务操作
 * 5. 需要记录操作日志
 * 示例：GUI按钮操作、宏命令、事务管理、操作历史
 */

// 命令接口
interface Command {
    void execute();
    void undo();
}

// 接收者
class Light {
    public void on() {
        System.out.println("灯开了");
    }

    public void off() {
        System.out.println("灯关了");
    }
}

class Stereo {
    public void on() {
        System.out.println("音响开了");
    }

    public void off() {
        System.out.println("音响关了");
    }

    public void setCD() {
        System.out.println("设置CD");
    }

    public void setVolume(int volume) {
        System.out.println("设置音量: " + volume);
    }
}

// 具体命令
class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }

    @Override
    public void undo() {
        light.on();
    }
}

class StereoOnWithCDCommand implements Command {
    private Stereo stereo;

    public StereoOnWithCDCommand(Stereo stereo) {
        this.stereo = stereo;
    }

    @Override
    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(10);
    }

    @Override
    public void undo() {
        stereo.off();
    }
}

// 空命令（用于默认设置）
class NoCommand implements Command {
    @Override
    public void execute() {
        System.out.println("空命令");
    }

    @Override
    public void undo() {
        System.out.println("撤销空命令");
    }
}

// 宏命令
class MacroCommand implements Command {
    private Command[] commands;

    public MacroCommand(Command[] commands) {
        this.commands = commands;
    }

    @Override
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }

    @Override
    public void undo() {
        for (int i = commands.length - 1; i >= 0; i--) {
            commands[i].undo();
        }
    }
}

// 调用者
class RemoteControl {
    private Command[] onCommands;
    private Command[] offCommands;
    private Command undoCommand;

    public RemoteControl() {
        onCommands = new Command[7];
        offCommands = new Command[7];

        Command noCommand = new NoCommand();
        for (int i = 0; i < 7; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
        undoCommand = noCommand;
    }

    public void setCommand(int slot, Command onCommand, Command offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void onButtonWasPushed(int slot) {
        onCommands[slot].execute();
        undoCommand = onCommands[slot];
    }

    public void offButtonWasPushed(int slot) {
        offCommands[slot].execute();
        undoCommand = offCommands[slot];
    }

    public void undoButtonWasPushed() {
        undoCommand.undo();
    }
}

// 使用示例
public class Command {
    public static void main(String[] args) {
        System.out.println("=== 命令模式示例 ===");

        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light();
        Light kitchenLight = new Light();
        Stereo stereo = new Stereo();

        LightOnCommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff = new LightOffCommand(livingRoomLight);

        LightOnCommand kitchenLightOn = new LightOnCommand(kitchenLight);
        LightOffCommand kitchenLightOff = new LightOffCommand(kitchenLight);

        StereoOnWithCDCommand stereoOnWithCD = new StereoOnWithCDCommand(stereo);
        Command stereoOff = new NoCommand();  // 简化

        remote.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remote.setCommand(1, kitchenLightOn, kitchenLightOff);
        remote.setCommand(2, stereoOnWithCD, stereoOff);

        System.out.println("\n打开客厅灯");
        remote.onButtonWasPushed(0);

        System.out.println("\n关闭客厅灯");
        remote.offButtonWasPushed(0);

        System.out.println("\n撤销");
        remote.undoButtonWasPushed();

        System.out.println("\n打开厨房灯");
        remote.onButtonWasPushed(1);

        System.out.println("\n打开音响");
        remote.onButtonWasPushed(2);

        System.out.println("\n=== 宏命令示例 ===");
        Command[] partyOn = {livingRoomLightOn, stereoOnWithCD};
        Command[] partyOff = {livingRoomLightOff, stereoOff};

        MacroCommand partyOnMacro = new MacroCommand(partyOn);
        MacroCommand partyOffMacro = new MacroCommand(partyOff);

        remote.setCommand(3, partyOnMacro, partyOffMacro);

        System.out.println("\n派对模式开");
        remote.onButtonWasPushed(3);

        System.out.println("\n派对模式关");
        remote.offButtonWasPushed(3);
    }
}
