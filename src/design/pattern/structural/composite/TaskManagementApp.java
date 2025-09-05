package design.pattern.structural.composite;

public class TaskManagementApp {

    public static void run() {
//        Creating Simple task
        Task task1 = new SimpleTask("Complete java code");
        Task task2 = new SimpleTask("Write Documentation");

//          Creating task list
        TaskList projectTasks = new TaskList("Project tasks");
        projectTasks.addTask(task1);
        projectTasks.addTask(task2);

//        Nested Tasks
        TaskList phase1Tasks = new TaskList("Phase1 Task");
        phase1Tasks.addTask(new SimpleTask("Design"));
        phase1Tasks.addTask(new SimpleTask("Implementation"));

        projectTasks.addTask(phase1Tasks);

        projectTasks.display();


    }
}
