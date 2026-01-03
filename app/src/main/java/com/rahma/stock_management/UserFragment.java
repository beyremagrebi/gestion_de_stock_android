package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rahma.stock_management.adapter.UserAdapter;

public class UserFragment extends Fragment {

    private UserAdapter adapter;

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> addUserLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                getActivity();
                if (result.getResultCode() == Activity.RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_user, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerUsers);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new UserAdapter(getContext());
        recyclerView.setAdapter(adapter);

        // Set the edit click listener
        adapter.setOnEditClickListener(position -> {
            Intent intent = new Intent(getContext(), EditUserActivity.class);
            intent.putExtra("position", position); // pass position to edit
            editUserLauncher.launch(intent);
        });

        FloatingActionButton fabAddUser = view.findViewById(R.id.fabAddUser);
        fabAddUser.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddUserActivity.class);
            addUserLauncher.launch(intent);
        });

        return view;
    }

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> editUserLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                getActivity();
                if (result.getResultCode() == Activity.RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

}
