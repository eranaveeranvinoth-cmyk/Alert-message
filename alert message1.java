package com.example.ex9_111; 
 
import android.content.DialogInterface; 
import android.os.Bundle; 
import android.util.Patterns; 
import android.widget.Button; 
import android.widget.EditText; 
import android.widget.Toast; 
 
import androidx.activity.EdgeToEdge; 
import androidx.appcompat.app.AlertDialog; 
import androidx.appcompat.app.AppCompatActivity; 
import androidx.core.graphics.Insets; 
import androidx.core.view.ViewCompat; 
import androidx.core.view.WindowInsetsCompat; 
 
public class MainActivity extends AppCompatActivity { 
 
    EditText email,fname,lname; 
    Button bun; 
 
    @Override 
    protected void onCreate(Bundle savedInstanceState) { 
        super.onCreate(savedInstanceState); 
        EdgeToEdge.enable(this); 
        setContentView(R.layout.activity_main); 
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> { 
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars()); 
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom); 
            return insets; 
        }); 
        fname=findViewById(R.id.editTextText); 
        lname=findViewById(R.id.editTextText2); 
        email = findViewById(R.id.etEmail); 
        bun = findViewById(R.id.button); 
        bun.setOnClickListener(v -> { 
            String inputEmail = email.getText().toString().trim(); 
            if (!Patterns.EMAIL_ADDRESS.matcher(inputEmail).matches()) { 
                AlertDialog.Builder b = new AlertDialog.Builder(this); 
                b.setTitle("Invalid ") 
                        .setMessage("The email address is invalid.") 
                        .setCancelable(true) 
                        .setPositiveButton("Try Again", (dialog, id) -> dialog.dismiss()); 
 
                AlertDialog alert = b.create(); 
                alert.show(); 
            } else { 
                Toast.makeText(MainActivity.this,"submitted successfully!!!",Toast.LENGTH_SHORT).show(); 
            } 
        }); 
    } 
 