package taskFlow.service;

import org.springframework.stereotype.Service;
import taskFlow.dto.TaskResponseDto;
import taskFlow.dto.UserResponseDto;
import taskFlow.enums.TaskStatus;
import taskFlow.model.Task;
import taskFlow.model.User;
import taskFlow.repository.TaskRepo;
import taskFlow.repository.UserRepository;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TaskRepo taskRepo;

    public UserService(UserRepository userRepository1, TaskRepo taskRepo){

        this.userRepository = userRepository1;
        this.taskRepo = taskRepo;
    }
    public User createUser(User user){

        return userRepository.save(user);
    }
    public List<UserResponseDto> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(user ->  new UserResponseDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                )).toList();
    }
    public Task createTask(int userId, Task task){
        User user = userRepository.findById(userId).orElseThrow();
        task.setUser(user);
        return taskRepo.save(task);
    }
    public Task updateTaskStatus(int taskId,TaskStatus status){
        Task task = taskRepo.findById(taskId).orElseThrow();

        task.setStatus(status);
        return taskRepo.save(task);
    }
    public List<TaskResponseDto> getTaskByUserId(int userId){
        return taskRepo.findUserById(userId)
                .stream()
                .map(task -> new TaskResponseDto(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getUser().getName()
                )).toList();
    }
    public Task updateTask(int taskId,Task task){
        Task existingTask = taskRepo.findById(taskId).orElseThrow(
                ()->new RuntimeException("Id not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());
        existingTask.setDueDate(task.getDueDate());
        return taskRepo.save(existingTask);
    }
}
