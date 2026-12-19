package com.example.blooddonor;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        Spinner spType = findViewById(R.id.spUserType);
        Spinner spBlood = findViewById(R.id.spBloodGroup);

        // fill spinners from arrays.xml
        spType.setAdapter(ArrayAdapter.createFromResource(this, R.array.user_types,
                android.R.layout.simple_spinner_dropdown_item));
        spBlood.setAdapter(ArrayAdapter.createFromResource(this, R.array.blood_groups,
                android.R.layout.simple_spinner_dropdown_item));

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            User u = new User();
            u.name = etName.getText().toString().trim();
            u.email = etEmail.getText().toString().trim();
            u.password = etPassword.getText().toString().trim();
            u.userType = spType.getSelectedItem().toString();
            u.bloodGroup = spBlood.getSelectedItem().toString();

            if (u.name.isEmpty() || u.email.isEmpty() || u.password.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            AppDao dao = AppDatabase.get(this).dao();
            if (dao.findByEmail(u.email) != null) {
                Toast.makeText(this, "Email already used", Toast.LENGTH_SHORT).show();
                return;
            }
            dao.insertUser(u);   // save in database
            Toast.makeText(this, "Registered! Please login.", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
