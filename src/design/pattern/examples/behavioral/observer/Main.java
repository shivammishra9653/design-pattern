package design.pattern.examples.behavioral.observer;
import java.util.*;
public class Main { public static void main(String[] args){ WeatherStation station=new WeatherStation(); station.addObserver(new PhoneDisplay()); station.addObserver(new TvDisplay()); station.setTemperature(27); }}
interface Observer{ void update(int temperature);} class PhoneDisplay implements Observer{ public void update(int temperature){ System.out.println("Phone: temp="+temperature);} } class TvDisplay implements Observer{ public void update(int temperature){ System.out.println("TV: temp="+temperature);} }
class WeatherStation{ private final List<Observer> observers=new ArrayList<>(); void addObserver(Observer observer){ observers.add(observer);} void setTemperature(int temperature){ for(Observer observer:observers) observer.update(temperature);} }
