package com.oasis.todoapp;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText taskInput;
    private Button addTaskButton, logoutButton;
    private LinearLayout tasksContainer;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        taskInput = findViewById(R.id.taskInput);
        addTaskButton = findViewById(R.id.addTaskButton);
        logoutButton = findViewById(R.id.logoutButton);
        tasksContainer = findViewById(R.id.tasksContainer);

        loadTasksFromDatabase();

        addTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String note = taskInput.getText().toString().trim();
                if (!note.isEmpty()) {
                    dbHelper.insertTask(note);
                    taskInput.setText("");
                    loadTasksFromDatabase(); // Refresh layout view dynamically
                } else {
                    Toast.makeText(MainActivity.this, "Task cannot be empty", Toast.LENGTH_SHORT).show();
                }
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Logged Out Safely", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                finish();
            }
        });
    }

    // Pulls records out of SQLite and programmatically injects dynamic layout rows
    private void loadTasksFromDatabase() {
        tasksContainer.removeAllViews(); // Clean slate refresh
        Cursor cursor = dbHelper.getAllTasks();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                final String id = cursor.getString(0);
                String content = cursor.getString(1);

                // Build a wrapper row layout for each item
                RelativeLayout itemRow = new RelativeLayout(this);
                itemRow.setPadding(16, 16, 16, 16);
                itemRow.setBackgroundColor(Color.parseColor("#EFEFEF"));
                
                // Add margins between items
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                layoutParams.setMargins(0, 0, 0, 12);
                itemRow.setLayoutParams(layoutParams);

                // Task Text
                TextView taskText = new TextView(this);
                taskText.setText(content);
                taskText.setTextSize(16);
                taskText.setTextColor(Color.BLACK);
                
                RelativeLayout.LayoutParams textParams = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                textParams.addRule(RelativeLayout.ALIGN_PARENT_LEFT);
                textParams.addRule(RelativeLayout.CENTER_VERTICAL);
                textParams.addRule(RelativeLayout.LEFT_OF, View.generateViewId());
                itemRow.addView(taskText, textParams);

                // Dynamic Deletion Button
                Button deleteBtn = new Button(this);
                deleteBtn.setText("X");
                deleteBtn.setBackgroundColor(Color.parseColor("#CC0000"));
                deleteBtn.setTextColor(Color.WHITE);
                
                RelativeLayout.LayoutParams btnParams = new RelativeLayout.LayoutParams(
                        100, 100); // explicit resolution squares
                btnParams.addRule(RelativeLayout.ALIGN_PARENT_RIGHT);
                btnParams.addRule(RelativeLayout.CENTER_VERTICAL);
                itemRow.addView(deleteBtn, btnParams);

                // Attach functional interaction triggers
                deleteBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dbHelper.deleteTask(id);
                        Toast.makeText(MainActivity.this, "Deleted permanently", Toast.LENGTH_SHORT).show();
                        loadTasksFromDatabase(); // Hot-reload view
                    }
                });

                tasksContainer.addView(itemRow);
            } while (cursor.moveToNext());
            cursor.close();
        }
    }
}