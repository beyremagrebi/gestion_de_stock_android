package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rahma.stock_management.adapter.ProductAdapter;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.model.Product;

public class ProductFragment extends Fragment {

    private ProductAdapter adapter;

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> addProductLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == AppCompatActivity.RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> editProductLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == AppCompatActivity.RESULT_OK) {
                    adapter.notifyDataSetChanged();
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_product, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ProductAdapter();
        recyclerView.setAdapter(adapter);


        View fab = view.findViewById(R.id.fabAddProduct);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddProductActivity.class);
            addProductLauncher.launch(intent);
        });

        adapter.setOnEditClickListener(position -> {
            Product product = ProductData.getInstance().getProductList().get(position);

            Intent intent = new Intent(getContext(), EditProductActivity.class);
            intent.putExtra("position", position);
            intent.putExtra("productName", product.getName());
            intent.putExtra("productCategory", product.getCategory().getName());
            intent.putExtra("productStock", product.getCurrentStock());

            editProductLauncher.launch(intent);
        });

        return view;
    }
}
