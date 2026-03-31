/**
 * 享元模式 (Flyweight Pattern)
 *
 * 设计原则：
 * - 单一职责原则：分离内在状态和外在状态
 * - 开闭原则：可以添加新的享元
 *
 * 适用场景：
 * 1. 系统中有大量相似对象
 * 2. 对象的大部分状态可以外部化
 * 3. 需要缓冲大量对象
 * 4. 内存使用是关键约束
 * 示例：字符串常量池、数据库连接池、游戏对象、文本编辑器
 */

import java.util.HashMap;
import java.util.Map;

// 享元接口
interface Shape {
    void draw(int x, int y);
}

// 具体享元
class Circle implements Shape {
    private String color;  // 内在状态（可共享）
    private int radius;    // 内在状态（可共享）

    public Circle(String color, int radius) {
        this.color = color;
        this.radius = radius;
    }

    @Override
    public void draw(int x, int y) {
        System.out.printf("画圆形 - 颜色: %s, 半径: %d, 位置: (%d, %d)%n",
                color, radius, x, y);
    }
}

// 享元工厂
class ShapeFactory {
    private static final Map<String, Shape> circleMap = new HashMap<>();

    public static Shape getCircle(String color) {
        Circle circle = (Circle) circleMap.get(color);

        if (circle == null) {
            circle = new Circle(color, 10);
           );  // 使用默认半径
            circleMap.put(color, circle);
            System.out.println("创建新圆形: " + color);
        }
        return circle;
    }
}

// 更实用的例子：文本编辑器中的字符
class Character {
    private char value;  // 内在状态
    private String font;  // 内在状态
    private int size;     // 内在状态

    public Character(char value, String font, int size) {
        this.value = value;
        this.font = font;
        this.size = size;
    }

    public void display(int x, int y) {  // x, y 是外在状态
        System.out.printf("字符 '%c' (%s %dpt) 位置: (%d, %d)%n",
                value, font, size, x, y);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Character)) return false;
        Character other = (Character) obj;
        return value == other.value && font.equals(other.font) && size == other.size;
    }

    @Override
    public int hashCode() {
        return value * 31 + font.hashCode() * 31 + size;
    }
}

class CharacterFactory {
    private static final Map<String, Character> charMap = new HashMap<>();

    public static Character getCharacter(char value, String font, int size) {
        String key = value + "_" + font + "_" + size;
        Character character = charMap.get(key);

        if (character == null) {
            character = new Character(value, font, size);
            charMap.put(key, character);
        }
        return character;
    }
}

// 使用示例
public class Flyweight {
    private static final String[] colors = {"Red", "Green", "Blue", "Black", "White"};

    public static void main(String[] args) {
        System.out.println("=== 基础享元模式示例 ===");

        for (int i = 0; i < 20; i++) {
            Circle circle = (Circle) ShapeFactory.getCircle(getRandomColor());
            circle.draw(getRandomX(), getRandomY());
        }

        System.out.println("=== 文本编辑器示例 ===");
        String text = "Hello World!";
        String font = "Arial";
        int size = 12;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            Character character = CharacterFactory.getCharacter(c, font, size);
            character.display(i * 10, 0);
        }

        // 重复字符会共享同一个对象
        Character h1 = CharacterFactory.getCharacter('H', font, size);
        Character h2 = CharacterFactory.getCharacter('H', font, size);
        System.out.println("是否共享: " + (h1 == h2));
    }

    private static String getRandomColor() {
        return colors[(int) (Math.random() * colors.length)];
    }

    private static int getRandomX() {
        return (int) (Math.random() * 100);
    }

    private static int getRandomY() {
        return (int) (Math.random() * 100);
    }
}
