package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.myapplication.adapters.TaskAdapter;
import com.example.myapplication.databinding.ActivityMainBinding;
import com.example.myapplication.models.Task;
import com.example.myapplication.storage.TaskStorage;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskInteractionListener {

    private ActivityMainBinding binding;
    private ArrayList<Task> taskList = new ArrayList<>();
    private TaskAdapter adapter;

    private final ActivityResultLauncher<Intent> activityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> loadTasks());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupViews();
        loadTasks();
    }

    private void setupViews() {
        // Welcome text
        SharedPreferences sharedPreferences = getSharedPreferences("LoginPref", MODE_PRIVATE);
        String username = sharedPreferences.getString("user", "");
        binding.welcomeText.setText(getString(R.string.welcome_message, username));

        // Adapter and RecyclerView
        adapter = new TaskAdapter(this);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        // Button listeners
        binding.addTaskBtn.setOnClickListener(v -> activityLauncher.launch(new Intent(this, AddTaskActivity.class)));

        binding.logoutBtn.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void loadTasks() {
        taskList = TaskStorage.loadTasks(this);
        adapter.submitList(new ArrayList<>(taskList)); // Submit a fresh copy
    }

    @Override
    public void onTaskDeleted(Task task) {
        taskList.remove(task);
        TaskStorage.saveTasks(this, taskList);
        loadTasks(); // Reload and refresh
    }

    @Override
    public void onTaskEdited(Task task) {
        Intent intent = new Intent(this, EditTaskActivity.class);
        intent.putExtra("taskId", task.getId());
        activityLauncher.launch(intent);
    }
}
