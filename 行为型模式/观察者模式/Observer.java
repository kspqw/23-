/**
 * 观察者模式 (Observer Pattern)
 *
 * 设计原则：
 * - 开闭原则：可以方便地添加新的观察者
 * - 单一职责原则：主题和观察者各自负责自己的职责
 * - 依赖倒置原则：依赖抽象接口
 *
 * 适用场景：
 * 1. 当一个对象的状态改变需要通知其他对象
 * 2. 需要实现广播机制
 * 3. 对象之间存在一对多依赖关系
 * 4. 需要解耦事件产生者和事件处理者
 * 示例：GUI事件处理、消息订阅、股票价格更新、消息推送
 */

import java.util.ArrayList;
import java.util.List;

// 观察者接口
interface Observer {
    void update(String message);
}

// 主题接口
interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}

// 具体主题
class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String news;

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }

    public void setNews(String news) {
        this.news = news;
        notifyObservers();
    }
}

// 具体观察者
class NewsChannel implements Observer {
    private String name;

    public NewsChannel(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " 收到新闻: " + message);
    }
}

// 更实用的例子：气象站
interface DisplayElement {
    void display();
}

interface WeatherDataSubject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}

class WeatherData implements WeatherDataSubject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(null);  // 这里可以使用参数传递数据
        }
    }

    public void measurementsChanged() {
        notifyObservers();
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}

class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temperature;
    private float humidity;
    private WeatherData weatherData;

    public CurrentConditionsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(String message) {
        this.temperature = weatherData.getTemperature();
        this.humidity = weatherData.getHumidity();
        display();
    }

    @Override
    public void display() {
        System.out.printf("当前条件: %.1fF 湿度 %.1f%%%n", temperature, humidity);
    }
}

class ForecastDisplay implements Observer, DisplayElement {
    private float currentPressure;
    private float lastPressure;
    private WeatherData weatherData;

    public ForecastDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(String message) {
        lastPressure = currentPressure;
        currentPressure = weatherData.getPressure();
        display();
    }

    @Override
    public void display() {
        System.out.print("天气预报: ");
        if (currentPressure > lastPressure) {
            System.out.println("天气转好");
        } else if (currentPressure < lastPressure) {
            System.out.println("天气转差");
        } else {
            System.out.println("天气维持现状");
        }
    }
}

// 使用示例
public class Observer {
    public static void main(String[] args) {
        System.out.println("=== 基础观察者模式示例 ===");
        NewsAgency agency = new NewsAgency();

        NewsChannel channel1 = new NewsChannel("央视新闻");
        NewsChannel channel2 = new NewsChannel("BBC新闻");
        NewsChannel channel3 = new NewsChannel("CNN新闻");

        agency.registerObserver(channel1);
        agency.registerObserver(channel2);
        agency.registerObserver(channel3);

        agency.setNews("今天发生重大新闻事件");

        System.out.println("\n=== 移除一个观察者 ===");
        agency.removeObserver(channel2);
        agency.setNews("后续新闻更新");

        System.out.println("\n=== 气象站示例 ===");
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        weatherData.setMeasurements(80, 65, 30.4f);
        weatherData.setMeasurements(82, 70, 29.2f);
        weatherData.setMeasurements(78, 90, 29.2f);
    }
}
