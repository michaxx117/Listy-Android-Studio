package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView ListViewPrezenty;
    ArrayList<String> prezenty;
    ArrayAdapter<String>arrayAdapter;
    EditText editTextPrezenty;
    Button buttonDodaj;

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
        prezenty = new ArrayList<>();
        prezenty.add("Klocki");
        prezenty.add("Perfumy");
        prezenty.add("Skarpetki");
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, prezenty);
        ListViewPrezenty =  findViewById(R.id.ListViewPrezenty);
        editTextPrezenty = findViewById(R.id.editTextPrezent);
        buttonDodaj = findViewById(R.id.button);
        ListViewPrezenty.setAdapter(arrayAdapter);
        ListViewPrezenty.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        view.setBackgroundColor(Color.GRAY);
                        prezenty.remove(i);
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
        buttonDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String prezent = editTextPrezenty.getText().toString();
                        prezenty.add(prezent);
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );


    }
}