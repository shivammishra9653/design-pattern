package design.pattern.examples.behavioral.memento;
import java.util.*;
public class Main { public static void main(String[] args){ Editor editor=new Editor(); History history=new History(); editor.setContent("v1"); history.save(editor.createState()); editor.setContent("v2"); editor.restore(history.undo()); System.out.println(editor.getContent()); }}
class Editor{ private String content; void setContent(String content){ this.content=content;} String getContent(){ return content;} State createState(){ return new State(content);} void restore(State state){ this.content=state.getContent(); }}
class State{ private final String content; State(String content){ this.content=content;} String getContent(){ return content;} }
class History{ private final Deque<State> stack=new ArrayDeque<>(); void save(State state){ stack.push(state);} State undo(){ return stack.pop(); }}
