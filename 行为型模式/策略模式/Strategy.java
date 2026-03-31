/**
 * 策略模式 (Strategy Pattern)
 *
 * 设计原则：
 * - 开闭原则：对扩展开放，对修改关闭
 * - 单一职责原则：每个策略只负责一个算法
 * - 依赖倒置原则：依赖抽象策略接口
 *
 * 适用场景：
 * 1. 需要在运行时选择不同的算法
 * 2. 有多个类只在算法上不同
 * 3. 需要隐藏算法的实现细节
 * 4. 策略之间可以相互替换
 * 示例：支付方式、排序算法、压缩算法、路由策略
 */

// 策略接口
interface SortingStrategy {
    void sort(int[] array);
}

// 具体策略：冒泡排序
class BubbleSort implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        System.out.println("使用冒泡排序");
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}

// 具体策略：快速排序
class QuickSort implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        System.out.println("使用快速排序");
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }
}

// 具体策略：选择排序
class SelectionSort implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        System.out.println("使用选择排序");
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }
}

// 上下文类
class SortContext {
    private SortingStrategy strategy;

    public SortContext(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeSort(int[] array) {
        strategy.sort(array);
    }
}

// 更实用的例子：支付策略
interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("通过信用卡 %s 支付 %.2f 元%n",
                maskCardNumber(cardNumber), amount);
    }

    private String maskCardNumber(String number) {
        return "****" + number.substring(number.length() - 4);
    }
}

class AlipayPayment implements PaymentStrategy {
    private String account;

    public AlipayPayment(String account) {
        this.account = account;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("通过支付宝 %s 支付 %.2f 元%n", account, amount);
    }
}

class WechatPayPayment implements PaymentStrategy {
    private String account;

    public WechatPayPayment(String account) {
        this.account = account;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("通过微信支付 %s 支付 %.2f 元%n", account, amount);
    }
}

class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public void checkout(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("未设置支付方式");
        }
        paymentStrategy.pay(amount);
    }
}

// 使用示例
public class Strategy {
    public static void main(String[] args) {
        System.out.println("=== 排序策略示例 ===");
        int[] array1 = {64, 34, 25, 12, 22, 11, 90};
        int[] array2 = array1.clone();
        int[] array3 = array1.clone();

        SortContext context = new SortContext(new BubbleSort());
        context.executeSort(array1);
        printArray(array1);

        context.setStrategy(new QuickSort());
        context.executeSort(array2);
        printArray(array2);

        context.setStrategy(new SelectionSort());
        context.executeSort(array3);
        printArray(array3);

        System.out.println("\n=== 支付策略示例 ===");
        ShoppingCart cart = new ShoppingCart();

        cart.setPaymentStrategy(new CreditCardPayment("1234567890123456"));
        cart.checkout(100.0);

        cart.setPaymentStrategy(new AlipayPayment("user@example.com"));
        cart.checkout(50.0);

        cart.setPaymentStrategy(new WechatPayPayment("wx123456"));
        cart.checkout(75.0);
    }

    private static void printArray(int[] array) {
        System.out.print("排序结果: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
