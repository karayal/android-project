package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityEditTaskBinding;
import com.example.myapplication.models.Task;
import com.example.myapplication.storage.TaskStorage;

import java.util.ArrayList;

public class EditTaskActivity extends AppCompatActivity {

    private ActivityEditTaskBinding binding;
    private String taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditTaskBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        taskId = getIntent().getStringExtra("taskId");

        // Load tasks and find the task to edit
        ArrayList<Task> tasks = TaskStorage.loadTasks(this);
        Task taskToEdit = null;
        for (Task task : tasks) {
            if (task.getId().equals(taskId)) {
                taskToEdit = task;
                break;
            }
        }

        if (taskToEdit != null) {
            binding.cityEdit.setText(taskToEdit.getCityName());
        }

        binding.saveBtn.setOnClickListener(v -> {
            String newCity = binding.cityEdit.getText().toString().trim();
            if (newCity.isEmpty()) {
                Toast.makeText(EditTaskActivity.this, "Enter a city name", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<Task> updatedTasks = TaskStorage.loadTasks(EditTaskActivity.this);
            for (Task task : updatedTasks) {
                if (task.getId().equals(taskId)) {
                    task.setCityName(newCity);
                    break;
                }
            }

            TaskStorage.saveTasks(EditTaskActivity.this, updatedTasks);
            Toast.makeText(EditTaskActivity.this, "City updated", Toast.LENGTH_SHORT).show();

            // Set the result and finish
            setResult(RESULT_OK, new Intent());
            finish();
        });
    }
}
