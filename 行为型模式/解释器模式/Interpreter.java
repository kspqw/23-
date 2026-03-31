/**
 * 解释器模式 (Interpreter Pattern)
 *
 * 设计原则：
 * - 单一职责原则：每个表达式类只负责一种解释
 * - 开闭原则：可以添加新的表达式类型
 *
 * 适用场景：
 * 1. 需要解释一个语言或语法
 * 2. 该语法可以表示为抽象语法树
 * 3. 语法不复杂
 * 4. 效率不是主要考虑因素
 * 示例：SQL解析、配置文件解析、正则表达式
 */

// 表达式接口
interface Expression {
    boolean interpret(String context);
}

// 终结符表达式：单词匹配
class WordExpression implements Expression {
    private String word;

    public WordExpression(String word) {
        this.word = word;
    }

    @Override
    public boolean interpret(String context) {
        return context.contains(word);
    }
}

// 终结符表达式：正则匹配
class RegexExpression implements Expression {
    private String pattern;

    public RegexExpression(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public boolean interpret(String context) {
        return context.matches(pattern);
    }
}

// 非终结符表达式：或
class OrExpression implements Expression {
    private Expression expr1;
    private Expression expr2;

    public OrExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public boolean interpret(String context) {
        return expr1.interpret(context) || expr2.interpret(context);
    }
}

// 非终结符表达式：且
class AndExpression implements Expression {
    private Expression expr1;
    private Expression expr2;

    public AndExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public boolean interpret(String context) {
        return expr1.interpret(context) && expr2.interpret(context);
    }
}

// 更实用的例子：数学表达式求值
abstract class MathExpression {
    public abstract int evaluate();
}

class NumberExpression extends MathExpression {
    private int number;

    public NumberExpression(int number) {
        this.number = number;
    }

    @Override
    public int evaluate() {
        return number;
    }
}

class AddExpression extends MathExpression {
    private MathExpression left;
    private MathExpression right;

    public AddExpression(MathExpression left, MathExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() + right.evaluate();
    }
}

class SubtractExpression extends MathExpression {
    private MathExpression left;
    private MathExpression right;

    public SubtractExpression(MathExpression left, MathExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() - right.evaluate();
    }
}

class MultiplyExpression extends MathExpression {
    private MathExpression left;
    private MathExpression right;

    public MultiplyExpression(MathExpression left, MathExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() * right.evaluate();
    }
}

// 使用示例
public class Interpreter {
    public static void main(String[] args) {
        System.out.println("=== 基础解释器示例 ===");

        // 构建表达式：(Hello || Hi) && Welcome
        Expression expr1 = new WordExpression("Hello");
        Expression expr2 = new WordExpression("Hi");
        Expression expr3 = new WordExpression("Welcome");

        Expression orExpr = new OrExpression(expr1, expr2);
        Expression andExpr = new AndExpression(orExpr, expr3);

        System.out.println("测试 'Hello and Welcome': " +
                andExpr.interpret("Hello and Welcome"));  // true

        System.out.println("测试 'Hi and Welcome': " +
                andExpr.interpret("Hi and Welcome"));  // true

        System.out.println("测试 'Goodbye and Welcome': " +
                andExpr.interpret("Goodbye and Welcome"));  // false

        System.out.println("测试 'Hello': " +
                andExpr.interpret("Hello"));  // false

        System.out.println("\n=== 数学表达式求值示例 ===");
        // 构建表达式: 5 + 3 * 2
        MathExpression exprA = new NumberExpression(5);
        MathExpression exprB = new NumberExpression(3);
        MathExpression exprC = new NumberExpression(2);

        MathExpression exprD = new MultiplyExpression(exprB, exprC);
        MathExpression exprE = new AddExpression(exprA, exprD);

        System.out.println("5 + 3 * 2 = " + exprE.evaluate());

        // 构建表达式: (10 - 2) * 3
        MathExpression exprF = new NumberExpression(10);
        MathExpression exprG = new NumberExpression(2);
        MathExpression exprH = new NumberExpression(3);

        MathExpression exprI = new SubtractExpression(exprF, exprG);
        MathExpression exprJ = new MultiplyExpression(exprI, exprH);

        System.out.println("(10 - 2) * 3 = " + exprJ.evaluate());
    }
}
