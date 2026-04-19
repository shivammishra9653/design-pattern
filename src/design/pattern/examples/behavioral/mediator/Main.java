package design.pattern.examples.behavioral.mediator;
import java.util.*;
public class Main { public static void main(String[] args){ ChatMediator room=new ChatRoom(); User alice=new User("Alice",room); User bob=new User("Bob",room); room.add(alice); room.add(bob); alice.send("Hi Bob"); }}
interface ChatMediator{ void add(User user); void send(String msg, User from);} class ChatRoom implements ChatMediator{ private final List<User> users=new ArrayList<>(); public void add(User user){ users.add(user);} public void send(String msg, User from){ for(User user:users) if(user!=from) user.receive(from.getName()+": "+msg); }}
class User{ private final String name; private final ChatMediator mediator; User(String name, ChatMediator mediator){ this.name=name; this.mediator=mediator;} String getName(){ return name;} void send(String msg){ mediator.send(msg,this);} void receive(String msg){ System.out.println(msg);} }
