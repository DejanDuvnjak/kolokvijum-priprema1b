package com.example.kolokvijum1b;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kolokvijum1b.model.Person;
import com.google.android.material.slider.Slider;

import android.widget.SeekBar;

public class PersonFragment extends Fragment {

    private RecyclerView recyclerView;
    private Button btnAddPerson;
    private PersonAdapter adapter;

    public PersonFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_person, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recyclerViewPersons);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PersonAdapter();
        recyclerView.setAdapter(adapter);

        btnAddPerson = view.findViewById(R.id.btnAddPerson);
        btnAddPerson.setOnClickListener(v -> showAddPersonDialog());
    }

    private void showAddPersonDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_person, null);

        EditText etName = dialogView.findViewById(R.id.etPersonName);
        SeekBar sliderAge = dialogView.findViewById(R.id.sliderAge);
        CheckBox cbActive = dialogView.findViewById(R.id.cbActive);
        Button btnConfirm = dialogView.findViewById(R.id.btnConfirm);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setView(dialogView)
                .create();

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnConfirm.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) return;

            int age = sliderAge.getProgress();
            Person person = new Person(name, age, cbActive.isChecked());
            adapter.addPerson(person);
            dialog.dismiss();
        });

        dialog.show();
    }
}