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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rahma.stock_management.adapter.CategoryAdapter;
import com.rahma.stock_management.data.CategoryData;
import com.rahma.stock_management.model.Category;

import java.util.List;

public class CategoryFragment extends Fragment {

    private CategoryAdapter adapter;

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> addCategoryLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                getActivity();
                if (result.getResultCode() == Activity.RESULT_OK) {
                    adapter.notifyDataSetChanged(); // refresh list after adding
                }
            });


    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> editCategoryLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                getActivity();
                if (result.getResultCode() == Activity.RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_category, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerCategories);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Category> categories = CategoryData.getInstance().getCategories();
        adapter = new CategoryAdapter(getContext(), categories);
        recyclerView.setAdapter(adapter);


        adapter.setOnEditClickListener(position -> {
            Category category = categories.get(position);

            Intent intent = new Intent(getContext(), EditCategoryActivity.class);
            intent.putExtra("position", position);
            intent.putExtra("categoryId", category.getId());
            intent.putExtra("categoryName", category.getName());
            intent.putExtra("categoryDescription", category.getDescription());

            editCategoryLauncher.launch(intent);
        });


        FloatingActionButton fabAddCategory = view.findViewById(R.id.fabAddCategory);
        fabAddCategory.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddCategoryActivity.class);
            addCategoryLauncher.launch(intent);
        });

        return view;
    }
}
