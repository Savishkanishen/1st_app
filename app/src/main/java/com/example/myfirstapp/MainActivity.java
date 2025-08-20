package com.example.myfirstapp;

import android.os.Bundle;
import android.util.Log;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

//variables
    private EditText num1;
    private EditText num2;
    private Button add;
    private TextView answer;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 =(EditText) findViewById(R.id.n1);
        num2=(EditText) findViewById(R.id.n2) ;
        add=(Button) findViewById(R.id.button);
        answer=(TextView)findViewById(R.id.textView);


        //get values

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int number1=Integer.parseInt(num1.getText().toString());
                int number2=Integer.parseInt(num2.getText().toString());

                //add the number
                int sum = number1+number2;

                // get the answer
                answer.setText("the answer is " + String. valueOf(sum));
            }
        });


        // Initialize database
        MyDatabaseHelper dbHelper = new MyDatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Insert sample data
        ContentValues values = new ContentValues();
        values.put("name", "Savishka");
        values.put("age", 22);
        db.insert("users", null, values);

        // Read and log data
        Cursor cursor = db.query("users", null, null, null, null, null, null);
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            int age = cursor.getInt(cursor.getColumnIndexOrThrow("age"));
            Log.d("DB_RESULT", "Name: " + name + ", Age: " + age);
        }

        cursor.close();
        db.close();
    }
}
