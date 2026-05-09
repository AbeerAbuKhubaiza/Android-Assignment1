package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    private Fragment2Binding binding;
    private OnFragment2Listener mListener;

    public interface OnFragment2Listener {
        void onDataSent(String name);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnFragment2Listener) {
            mListener = (OnFragment2Listener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        binding = Fragment2Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        binding.btnContinueF2.setOnClickListener(v -> {

            String name = binding.etName.getText().toString().trim();
            String email = binding.etEmail.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                binding.etName.setError("Enter your name");
                return;
            }

            if (TextUtils.isEmpty(email)) {
                binding.etEmail.setError("Enter your email");
                return;
            }

            if (mListener != null) {
                mListener.onDataSent(name);
            }
        });
    }
}