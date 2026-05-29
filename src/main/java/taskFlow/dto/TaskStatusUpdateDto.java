package taskFlow.dto;

import taskFlow.enums.TaskStatus;

public class TaskStatusUpdateDto {
    private TaskStatus status;

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
