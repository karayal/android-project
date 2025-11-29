package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityAddTaskBinding;
import com.example.myapplication.models.Task;
import com.example.myapplication.storage.TaskStorage;

import java.util.ArrayList;

public class AddTaskActivity extends AppCompatActivity {

    private ActivityAddTaskBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddTaskBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.saveBtn.setOnClickListener(v -> {
            String city = binding.cityEdit.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(AddTaskActivity.this, "Enter a city name", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<Task> tasks = TaskStorage.loadTasks(AddTaskActivity.this);
            tasks.add(new Task(city));
            TaskStorage.saveTasks(AddTaskActivity.this, tasks);

            Toast.makeText(AddTaskActivity.this, "City added", Toast.LENGTH_SHORT).show();

            // Set the result and finish
            setResult(RESULT_OK, new Intent());
            finish();
        });
    }
}
