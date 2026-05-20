package com.example.android_lab_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity
        implements InputFragment.OnOkClickListener {

    private static final String TAG_INPUT  = "INPUT_FRAGMENT";
    private static final String TAG_RESULT = "RESULT_FRAGMENT";

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        Button btnOpen = findViewById(R.id.buttonOpen);
        btnOpen.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.fragmentContainerInput, new InputFragment(), TAG_INPUT)
                    .commit();
        }
    }

    @Override
    public void onOkClicked(String text, int typefaceStyle) {
        String fontName;
        switch (typefaceStyle) {
            case 1:  fontName = "Serif";      break;
            case 2:  fontName = "Monospace";  break;
            default: fontName = "Sans Serif"; break;
        }

        // Запис до SQLite
        long id = dbHelper.insertRecord(text, fontName);

        String message = (id != -1)
                ? "Запис збережено (id=" + id + ")"
                : "Помилка збереження!";
        android.widget.Toast.makeText(this, message,
                android.widget.Toast.LENGTH_SHORT).show();

        ResultFragment resultFragment = ResultFragment.newInstance(text, typefaceStyle);
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        if (fm.findFragmentByTag(TAG_RESULT) != null) {
            ft.replace(R.id.fragmentContainerResult, resultFragment, TAG_RESULT);
        } else {
            ft.add(R.id.fragmentContainerResult, resultFragment, TAG_RESULT);
        }
        ft.commit();
    }

    public void onCancelClicked() {
        FragmentManager fm = getSupportFragmentManager();

        androidx.fragment.app.Fragment resultFrag = fm.findFragmentByTag(TAG_RESULT);
        if (resultFrag != null) {
            fm.beginTransaction().remove(resultFrag).commit();
        }

        InputFragment inputFrag = (InputFragment) fm.findFragmentByTag(TAG_INPUT);
        if (inputFrag != null) {
            inputFrag.clearForm();
        }
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}