package taskFlow.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import taskFlow.enums.TaskPriority;
import taskFlow.enums.TaskStatus;

import java.time.LocalDate;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank
    private String title;

    private String description;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.PENDING;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority = TaskPriority.HIGH;

    private String test;

    public Task(){

    }
    public Task(
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority
    ){
        this.title = title;
        this.description = description;
       // this.status = TaskStatus.PENDING;
        //this.priority = TaskPriority.MEDIUM;
    }
    public int getId(){ return id;}
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public User getUser(){
        return user;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public LocalDate getDueDate(){ return dueDate;}
    public TaskPriority getPriority() {return priority;}
    public void setTitle(String title){
        this.title = title;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setUser(User user){
        this.user = user;
    }
    /*public void setStatus(TaskStatus status) {
        this.status = status;
    }*/
    public void setDueDate(LocalDate dueDate){this.dueDate = dueDate;}
    //public void setPriority(TaskPriority priority) {this.priority = priority;}
    public void setStatus(TaskStatus status) {
        System.out.println("SET STATUS CALLED: " + status);
        this.status = status;
    }

    public void setPriority(TaskPriority priority) {
        System.out.println("SET PRIORITY CALLED: " + priority);
        this.priority = priority;
    }
    public String getTest(){
        return test;
    }
    public void setTest(){
        this.test = test;
    }
}
