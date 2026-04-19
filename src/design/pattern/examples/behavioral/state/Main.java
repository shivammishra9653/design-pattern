package design.pattern.examples.behavioral.state;
public class Main { public static void main(String[] args){ TrafficLight light=new TrafficLight(); light.request(); light.request(); }}
interface LightState{ void next(TrafficLight context);} class RedState implements LightState{ public void next(TrafficLight context){ System.out.println("Red -> Green"); context.setState(new GreenState()); }}
class GreenState implements LightState{ public void next(TrafficLight context){ System.out.println("Green -> Red"); context.setState(new RedState()); }} class TrafficLight{ private LightState state=new RedState(); void setState(LightState state){ this.state=state;} void request(){ state.next(this);} }
