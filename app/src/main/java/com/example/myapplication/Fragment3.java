package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    private Fragment3Binding binding;

    private static final String KEY_NAME = "name_key";

    private OnCheckboxChangedListener mListener;

    public interface OnCheckboxChangedListener {
        void onCheckboxChanged(boolean isChecked);
    }

    public static Fragment3 newInstance(String name) {

        Fragment3 fragment = new Fragment3();

        Bundle args = new Bundle();
        args.putString(KEY_NAME, name);

        fragment.setArguments(args);

        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnCheckboxChangedListener) {
            mListener = (OnCheckboxChangedListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        binding = Fragment3Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {

            String receivedName = getArguments().getString(KEY_NAME);

            binding.tvWelcome.setText("Welcome, " + receivedName + " 💖");
        }

        binding.cbConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (mListener != null) {
                mListener.onCheckboxChanged(isChecked);
            }

            if (isChecked) {

                binding.btnFinish.setEnabled(true);
                binding.btnFinish.setText("Finish");

            } else {

                binding.btnFinish.setEnabled(false);
                binding.btnFinish.setText("Continue");
            }
        });

        binding.btnFinish.setOnClickListener(v -> {

            Toast.makeText(getContext(),
                    "Onboarding Completed Successfully ",
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}