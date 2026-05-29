package taskFlow.controller;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import taskFlow.dto.TaskResponseDto;
import taskFlow.dto.TaskStatusUpdateDto;
import taskFlow.dto.UserResponseDto;
import taskFlow.enums.TaskStatus;
import taskFlow.model.Task;
import taskFlow.model.User;
import taskFlow.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user){

        return userService.createUser(user);
    }

    @GetMapping
    public List<UserResponseDto> getUsers(){
        return userService.getAllUsers();
    }
    @PostMapping("/{id}/tasks")
    public Task createTask(@PathVariable int id,@RequestBody Task task){

        return userService.createTask(id,task);
    }
   @PutMapping("/tasks/{taskId}/status")
    public Task updateTaskStatus(@PathVariable int taskId, @RequestBody TaskStatusUpdateDto dto){
        return userService.updateTaskStatus(taskId,dto.getStatus());
    }

    @GetMapping("/{id}/tasks")
    public List<TaskResponseDto> findTaskById(@PathVariable int id){
        return userService.getTaskByUserId(id);
    }
    /*@PutMapping("/tasks/{taskId}")
    public Task updateTask(@PathVariable int taskId,@RequestBody Task task){
        return userService.updateTask(taskId,task);
    }*/
    @PutMapping("/tasks/{taskId}")
    public Task updateTask(
            @PathVariable int taskId,
            @RequestBody Task task
    ){
        System.out.println(task.getStatus());
        System.out.println(task.getPriority());
        return task;
    }

}
