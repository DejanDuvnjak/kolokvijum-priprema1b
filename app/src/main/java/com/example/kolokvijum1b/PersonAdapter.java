package com.example.kolokvijum1b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kolokvijum1b.model.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonAdapter extends RecyclerView.Adapter<PersonAdapter.PersonViewHolder> {

    private final List<Person> persons = new ArrayList<>();

    @NonNull
    @Override
    public PersonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_person, parent, false);
        return new PersonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PersonViewHolder holder, int position) {
        Person person = persons.get(position);
        holder.tvName.setText(person.getName());
        holder.tvAge.setText("Godine: " + person.getAge());
        holder.tvActive.setText(person.isActive() ? "Active: Da" : "Active: Ne");
    }

    @Override
    public int getItemCount() {
        return persons.size();
    }

    public void addPerson(Person person) {
        persons.add(person);
        notifyItemInserted(persons.size() - 1);
    }

    static class PersonViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAge, tvActive;

        PersonViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPersonName);
            tvAge = itemView.findViewById(R.id.tvPersonAge);
            tvActive = itemView.findViewById(R.id.tvPersonActive);
        }
    }
}