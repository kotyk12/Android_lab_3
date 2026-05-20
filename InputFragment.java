package com.example.android_lab_3;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {

    /** Інтерфейс для передачі даних у Activity */
    public interface OnOkClickListener {
        void onOkClicked(String text, int typefaceStyle);
    }

    private OnOkClickListener listener;

    private RadioGroup radioGroupFonts;
    private EditText   editTextInput;
    private Button     buttonOK;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnOkClickListener) {
            listener = (OnOkClickListener) context;
        } else {
            throw new RuntimeException(context + " must implement OnOkClickListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_input, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        radioGroupFonts = view.findViewById(R.id.radioGroupFonts);
        editTextInput   = view.findViewById(R.id.editTextInput);
        buttonOK        = view.findViewById(R.id.buttonOK);

        buttonOK.setOnClickListener(v -> {
            String inputText = editTextInput.getText().toString().trim();
            int selectedId   = radioGroupFonts.getCheckedRadioButtonId();

            if (inputText.isEmpty() || selectedId == -1) {
                Toast.makeText(getContext(),
                        "Будь ласка, введіть текст та виберіть шрифт",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Визначаємо стиль шрифту за вибором RadioButton
            int typefaceStyle;
            if (selectedId == R.id.radioSans) {
                typefaceStyle = 0; // SANS_SERIF
            } else if (selectedId == R.id.radioSerif) {
                typefaceStyle = 1; // SERIF
            } else {
                typefaceStyle = 2; // MONOSPACE
            }

            if (listener != null) {
                listener.onOkClicked(inputText, typefaceStyle);
            }
        });
    }

    /** Очищає поля форми (викликається з Activity після Cancel) */
    public void clearForm() {
        editTextInput.setText("");
        radioGroupFonts.clearCheck();
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}