/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.habitlist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.ui.create.CreateFragment;
import de.hsos.prog3.habity.ui.detail.DetailFragment;

public class ListFragment extends Fragment {

    private ListAdapter adapter;
    private ListViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_list, container, false);

        TextView tvGreeting = view.findViewById(R.id.greeting);

        ImageButton btnAdd = view.findViewById(R.id.btn_add);

        btnAdd.setOnClickListener(v -> requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new CreateFragment()).addToBackStack("create").commit());

        RecyclerView recyclerView = view.findViewById(R.id.rv_habits);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new ListAdapter();
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this, new ListViewModelFactory(requireContext())).get(ListViewModel.class);

        adapter.setOnHabitListener(new ListAdapter.OnHabitListener() {

            @Override
            public void onHabitCheckClicked(long habitId) {
                viewModel.onCheckHabit(habitId);
            }

            @Override
            public void onHabitClicked(long habitId) {
                requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, DetailFragment.newInstance(habitId)).addToBackStack("detail").commit();
            }
        });

        viewModel.getHabits().observe(getViewLifecycleOwner(), uiModels -> adapter.setHabits(uiModels));

        viewModel.getName().observe(getViewLifecycleOwner(), name -> {
            if (name == null || name.isBlank()) {
                tvGreeting.setText(getString(R.string.hello_no_name));
            } else {
                tvGreeting.setText(getString(R.string.hello, name));
            }
        });

        viewModel.getToastMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null && !message.isBlank()) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.reload();
    }

}