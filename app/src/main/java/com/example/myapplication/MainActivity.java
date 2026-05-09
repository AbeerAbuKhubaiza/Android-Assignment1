package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
        implements Fragment1.OnFragment1Listener,
        Fragment2.OnFragment2Listener,
        Fragment3.OnCheckboxChangedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.fragment_container, new Fragment1())
                    .commit();
        }
    }

    @Override
    public void onStartOnboarding() {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new Fragment2())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onDataSent(String name) {

        Fragment3 fragment3 = Fragment3.newInstance(name);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3)
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onCheckboxChanged(boolean isChecked) {

        if (isChecked) {

            Toast.makeText(this,
                    "Checkbox Checked ",
                    Toast.LENGTH_SHORT).show();

        } else {

            Toast.makeText(this,
                    "Checkbox Unchecked ",
                    Toast.LENGTH_SHORT).show();
        }
    }
}