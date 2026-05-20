package com.example.android_lab_3;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView       listView;
    private TextView       textViewEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // Кнопка «назад» у ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Збережені записи");
        }

        dbHelper      = new DatabaseHelper(this);
        listView      = findViewById(R.id.listViewHistory);
        textViewEmpty = findViewById(R.id.textViewEmpty);
        Button btnClear = findViewById(R.id.buttonClear);

        loadData();

        btnClear.setOnClickListener(v -> {
            dbHelper.clearAll();
            loadData();
            Toast.makeText(this, "Сховище очищено", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadData() {
        List<String> records = dbHelper.getAllRecords();

        if (records.isEmpty()) {
            listView.setVisibility(android.view.View.GONE);
            textViewEmpty.setVisibility(android.view.View.VISIBLE);
        } else {
            textViewEmpty.setVisibility(android.view.View.GONE);
            listView.setVisibility(android.view.View.VISIBLE);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    records);
            listView.setAdapter(adapter);
        }
    }

    // Обробка кнопки «назад» у ActionBar
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}