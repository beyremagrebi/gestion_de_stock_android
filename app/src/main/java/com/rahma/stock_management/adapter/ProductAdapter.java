package com.rahma.stock_management.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rahma.stock_management.R;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.model.Product;
import com.google.android.material.button.MaterialButton;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private final ProductData productData;
    private OnEditClickListener editClickListener;

    public ProductAdapter() {
        this.productData = ProductData.getInstance();
    }

    public interface OnEditClickListener {
        void onEditClick(int position);
    }

    public void setOnEditClickListener(OnEditClickListener listener) {
        this.editClickListener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productData.getProductList().get(position);

        holder.name.setText(product.getName());
        holder.category.setText(product.getCategory().getName());
        holder.stock.setText("Stock: " + product.getCurrentStock());

        // Delete product
        holder.btnDelete.setOnClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION) {
                new androidx.appcompat.app.AlertDialog.Builder(v.getContext())
                        .setTitle("Delete Product")
                        .setMessage("Are you sure you want to delete \"" + product.getName() + "\"?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            productData.removeProduct(adapterPosition);
                            notifyItemRemoved(adapterPosition);
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        holder.btnEdit.setOnClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION && editClickListener != null) {
                editClickListener.onEditClick(adapterPosition);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productData.getProductList().size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView name, category, stock;
        MaterialButton btnDelete, btnEdit;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvProductName);
            category = itemView.findViewById(R.id.tvCategory);
            stock = itemView.findViewById(R.id.tvStock);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }
}
