package com.re.taskmanager.controller;

import com.re.taskmanager.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    // Lưu tạm trong List (không dùng DB theo yêu cầu)
    private final List<TaskItem> taskList = new ArrayList<>();

    public TaskController() {
        // Mock data — ít nhất 3 công việc mẫu (Yêu cầu 2)
        taskList.add(new TaskItem("T001", "Hoàn thiện báo cáo thực tập",
                LocalDate.now().plusDays(5), "HIGH"));
        taskList.add(new TaskItem("T002", "Ôn tập môn Java Web",
                LocalDate.now().plusDays(10), "MEDIUM"));
        taskList.add(new TaskItem("T003", "Nộp bài kiểm tra giữa kỳ",
                LocalDate.now().plusDays(3), "HIGH"));
        taskList.add(new TaskItem("T004", "Đọc tài liệu Spring MVC",
                LocalDate.now().plusDays(14), "LOW"));
    }

    // Yêu cầu 2: GET /tasks — hiển thị danh sách
    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("taskList", taskList);
        return "task-list";
    }

    // Yêu cầu 3: GET /tasks/new — hiển thị form thêm mới
    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    // Yêu cầu 4: POST /tasks/new — xử lý submit form
    @PostMapping("/tasks/new")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                           BindingResult result) {

        // Dữ liệu KHÔNG hợp lệ → trả về form, giữ dữ liệu đã nhập, hiển thị lỗi
        if (result.hasErrors()) {
            return "task-form";
        }

        // Sinh ID tự động nếu chưa có
        if (taskItem.getId() == null || taskItem.getId().isBlank()) {
            taskItem.setId("T" + String.format("%03d", taskList.size() + 1));
        }

        // Dữ liệu hợp lệ → thêm vào list rồi REDIRECT (tránh duplicate khi F5)
        taskList.add(taskItem);
        return "redirect:/tasks";
    }
}