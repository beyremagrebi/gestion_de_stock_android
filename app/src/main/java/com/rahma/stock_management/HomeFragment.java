package com.rahma.stock_management;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.rahma.stock_management.data.CategoryData;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.data.StockEntryData;
import com.rahma.stock_management.data.StockExitData;
import com.rahma.stock_management.data.UserData;

public class HomeFragment extends Fragment {

    private TextView tvProductCount, tvCategoryCount, tvUserCount, tvEntryCount, tvExitCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tvProductCount = view.findViewById(R.id.tvProductCount);
        tvCategoryCount = view.findViewById(R.id.tvCategoryCount);
        tvUserCount = view.findViewById(R.id.tvUserCount);
        tvEntryCount = view.findViewById(R.id.tvEntryCount);
        tvExitCount = view.findViewById(R.id.tvExitCount);

        updateDashboard();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        updateDashboard();
    }

    private void updateDashboard() {
        tvProductCount.setText(String.valueOf(ProductData.getInstance().getProductList().size()));
        tvCategoryCount.setText(String.valueOf(CategoryData.getInstance().getCategories().size()));
        tvUserCount.setText(String.valueOf(UserData.getInstance().getUsers().size()));
        tvEntryCount.setText(String.valueOf(StockEntryData.getInstance().getStockEntries().size()));
        tvExitCount.setText(String.valueOf(StockExitData.getInstance().getStockExits().size()));
    }
}
