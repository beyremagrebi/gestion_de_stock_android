package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rahma.stock_management.adapter.StockExitAdapter;

@SuppressLint("NotifyDataSetChanged")
public class ExitStockFragment extends Fragment {

    private StockExitAdapter adapter;

    // Launcher to handle edit result

    {
        registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    getActivity();
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        // Refresh the adapter
                        adapter.notifyDataSetChanged();
                    }
                }
        );
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_exit_stock, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerExitStock);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new StockExitAdapter(getContext()) {

        };
        recyclerView.setAdapter(adapter);

        FloatingActionButton fabAddExit = view.findViewById(R.id.fabAddExitStock);
        fabAddExit.setOnClickListener(v -> startActivity(new Intent(getContext(), AddStockExitActivity.class)));

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}
