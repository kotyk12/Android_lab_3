package com.example.android_lab_3;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ResultFragment extends Fragment {

    private static final String ARG_TEXT     = "arg_text";
    private static final String ARG_TYPEFACE = "arg_typeface";

    public static ResultFragment newInstance(String text, int typefaceStyle) {
        ResultFragment fragment = new ResultFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TEXT, text);
        args.putInt(ARG_TYPEFACE, typefaceStyle);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_result, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textViewResult = view.findViewById(R.id.textViewResult);
        Button   buttonCancel   = view.findViewById(R.id.buttonCancel);

        if (getArguments() != null) {
            String text         = getArguments().getString(ARG_TEXT, "");
            int    typefaceCode = getArguments().getInt(ARG_TYPEFACE, 0);

            textViewResult.setText(text);

            Typeface typeface;
            switch (typefaceCode) {
                case 1:  typeface = Typeface.SERIF;      break;
                case 2:  typeface = Typeface.MONOSPACE;  break;
                default: typeface = Typeface.SANS_SERIF; break;
            }
            textViewResult.setTypeface(typeface);
        }

        buttonCancel.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).onCancelClicked();
            }
        });
    }
}