package taskFlow.dto;

import taskFlow.enums.TaskStatus;

public class TaskResponseDto {
    private int id;
    private String title;
    private String description;
    private TaskStatus status;
    private String userName;

    public TaskResponseDto(
        int id,
        String title,
        String description,
        TaskStatus status,
        String userName
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.userName = userName;
    }
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getUserName() {
        return userName;
    }
}
