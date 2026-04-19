package design.pattern.examples.structural.decorator;
public class Main { public static void main(String[] args){ Message message=new EncryptedMessage(new TextMessage("hello")); System.out.println(message.content()); }}
interface Message{ String content(); } class TextMessage implements Message{ private final String text; TextMessage(String text){ this.text=text;} public String content(){ return text; }}
class EncryptedMessage implements Message{ private final Message base; EncryptedMessage(Message base){ this.base=base;} public String content(){ return "ENC("+base.content()+")"; }}
