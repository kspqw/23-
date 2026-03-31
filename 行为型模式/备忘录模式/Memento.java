/**
 * 备忘录模式 (Memento Pattern)
 *
 * 设计原则：
 * - 单一职责原则：备忘录只负责存储状态
 * - 开闭原则：不影响原对象的封装性
 *
 * 适用场景：
 * 1. 需要保存和恢复对象状态
 * 2. 不希望破坏对象的封装性
 * 3. 需要实现撤销和重做功能
 * 示例：文本编辑器、游戏存档、事务回滚、表单数据
 */

// 备忘录类
class Memento {
    private String state;

    public Memento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}

// 原发器类
class Originator {
    private String state;

    public void setState(String state) {
        this.state = state;
        System.out.println("设置状态: " + state);
    }

    public String getState() {
        return state;
    }

    // 创建备忘录
    public Memento saveStateToMemento() {
        return new Memento(state);
    }

    // 从备忘录恢复状态
    public void getStateFromMemento(Memento memento) {
        state = memento.getState();
        System.out.println("恢复状态: " + state);
    }
}

// 负责人类
class Caretaker {
    private List<Memento> mementoList = new ArrayList<>();

    public void add(Memento state) {
        mementoList.add(state);
    }

    public Memento get(int index) {
        return mementoList.get(index);
    }
}

// 更实用的例子：文本编辑器
class TextEditorMemento {
    private String text;
    private int cursorPosition;

    public TextEditorMemento(String text, int cursorPosition) {
        this.text = text;
        this.cursorPosition = cursorPosition;
    }

    public String getText() {
        return text;
    }

    public int getCursorPosition() {
        return cursorPosition;
    }
}

class TextEditor {
    private String text = "";
    private int cursorPosition = 0;

    public void type(String newText) {
        text += newText;
        cursorPosition += newText.length();
        System.out.println("输入: '" + newText + "'");
    }

    public void delete(int length) {
        if (length <= text.length()) {
            text = text.substring(0, text.length() - length);
            cursorPosition -= length;
            System.out.println("删除 " + length + " 个字符");
        }
    }

    public TextEditorMemento save() {
        return new TextEditorMemento(text, cursorPosition);
    }

    public void restore(TextEditorMemento memento) {
        text = memento.getText();
        cursorPosition = memento.getCursorPosition();
        System.out.println("恢复: '" + text + "'");
    }

    @Override
    public String toString() {
        return "文本: '" + text + "', 光标位置: " + cursorPosition;
    }
}

class TextEditorHistory {
    private List<TextEditorMemento> history = new ArrayList<>();
    private int current = -1;

    public void push(TextEditorMemento memento) {
        // 删除当前位置之后的所有历史
        while (current < history.size() - 1) {
            history.remove(history.size() - 1);
        }
        history.add(memento);
        current++;
    }

    public TextEditorMemento undo() {
        if (current > 0) {
            current--;
            return history.get(current);
        }
        return null;
    }

    public TextEditorMemento redo() {
        if (current < history.size() - 1) {
            current++;
            return history.get(current);
        }
        return null;
    }
}

// 使用示例
import java.util.ArrayList;
import java.util.List;

public class Memento {
    public static void main(String[] args) {
        System.out.println("=== 基础备忘录示例 ===");
        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        originator.setState("State #1");
        caretaker.add(originator.saveStateToMemento());

        originator.setState("State #2");
        caretaker.add(originator.saveStateToMemento());

        originator.setState("State #3");
        caretaker.add(originator.saveStateToMemento());

        System.out.println("当前状态: " + originator.getState());
        originator.getStateFromMemento(caretaker.get(0));
        System.out.println("第一个保存状态: " + originator.getState());
        originator.getStateFromMemento(caretaker.get(1));
        System.out.println("第二个保存状态: " + originator.getState());

        System.out.println("\n=== 文本编辑器示例 ===");
        TextEditor editor = new TextEditor();
        TextEditorHistory history = new TextEditorHistory();

        // 保存初始状态
        history.push(editor.save());

        editor.type("Hello");
        history.push(editor.save());

        editor.type(" World");
        history.push(editor.save());

        System.out.println(editor);

        System.out.println("\n撤销:");
        editor.restore(history.undo());
        System.out.println(editor);

        System.out.println("\n重做:");
        editor.restore(history.redo());
        System.out.println(editor);

        System.out.println("\n撤销两次:");
        editor.restore(history.undo());
        System.out.println(editor);
        editor.restore(history.undo());
        System.out.println(editor);
    }
}
