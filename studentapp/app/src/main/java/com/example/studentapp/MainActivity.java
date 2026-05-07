package com.example.studentapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.database.Cursor;

public class MainActivity extends AppCompatActivity {

    EditText roll, name, address, percentage;
    Button insert, view;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        roll = findViewById(R.id.roll);
        name = findViewById(R.id.name);
        address = findViewById(R.id.address);
        percentage = findViewById(R.id.percentage);

        insert = findViewById(R.id.btnInsert);
        view = findViewById(R.id.btnView);

        db = new DBHelper(this);

        insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(roll.getText().toString().isEmpty() ||
                        name.getText().toString().isEmpty() ||
                        address.getText().toString().isEmpty() ||
                        percentage.getText().toString().isEmpty()) {

                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                int r = Integer.parseInt(roll.getText().toString());
                String n = name.getText().toString();
                String a = address.getText().toString();
                float p = Float.parseFloat(percentage.getText().toString());

                boolean result = db.insertData(r, n, a, p);

                if(result)
                    Toast.makeText(MainActivity.this, "Data Inserted", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(MainActivity.this, "Error inserting data", Toast.LENGTH_SHORT).show();
            }
        });

        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Cursor cursor = db.getAllData();

                if(cursor.getCount() == 0) {
                    Toast.makeText(MainActivity.this, "No Data Found", Toast.LENGTH_SHORT).show();
                    return;
                }

                StringBuffer buffer = new StringBuffer();

                while(cursor.moveToNext()) {
                    buffer.append("Roll No: ").append(cursor.getString(0)).append("\n");
                    buffer.append("Name: ").append(cursor.getString(1)).append("\n");
                    buffer.append("Address: ").append(cursor.getString(2)).append("\n");
                    buffer.append("Percentage: ").append(cursor.getString(3)).append("\n\n");
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Student Details");
                builder.setMessage(buffer.toString());
                builder.setPositiveButton("OK", null);
                builder.show();
            }
        });
    }
}