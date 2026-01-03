package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rahma.stock_management.adapter.StockEntryAdapter;

public class EntryStockFragment extends Fragment {

    private StockEntryAdapter adapter;

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> addEditLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == getActivity().RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_entry_stock, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerStockEntries);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new StockEntryAdapter(getContext(), addEditLauncher);
        recyclerView.setAdapter(adapter);

        FloatingActionButton fabAddEntry = view.findViewById(R.id.fabAddStockEntry);
        fabAddEntry.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddStockEntryActivity.class);
            addEditLauncher.launch(intent);
        });

        return view;
    }
}
