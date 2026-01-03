package com.rahma.stock_management.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rahma.stock_management.EditStockEntryActivity;
import com.rahma.stock_management.R;
import com.rahma.stock_management.data.StockEntryData;
import com.rahma.stock_management.model.StockEntry;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class StockEntryAdapter extends RecyclerView.Adapter<StockEntryAdapter.ViewHolder> {

    private final Context context;
    private final StockEntryData data = StockEntryData.getInstance();
    private final androidx.activity.result.ActivityResultLauncher<Intent> editLauncher;

    public StockEntryAdapter(Context context,
                             androidx.activity.result.ActivityResultLauncher<Intent> editLauncher) {
        this.context = context;
        this.editLauncher = editLauncher;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_stock_entry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StockEntry entry = data.getStockEntries().get(position);

        holder.tvProduct.setText(entry.getProduct().getName());
        holder.tvUser.setText(entry.getUser().getName());
        holder.tvQuantity.setText("Quantity: " + entry.getQuantity());


        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        holder.tvDate.setText("Date: " + sdf.format(entry.getDate()));


        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            Intent intent = new Intent(context, EditStockEntryActivity.class);
            intent.putExtra("position", pos);
            editLauncher.launch(intent);
        });


        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            new AlertDialog.Builder(context)
                    .setTitle("Delete Entry")
                    .setMessage("Are you sure you want to delete this stock entry?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        data.deleteStockEntry(pos);
                        notifyItemRemoved(pos);
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return data.getStockEntries().size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProduct, tvUser, tvQuantity, tvDate;
        MaterialButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProduct = itemView.findViewById(R.id.tvEntryProduct);
            tvUser = itemView.findViewById(R.id.tvEntryUser);
            tvQuantity = itemView.findViewById(R.id.tvEntryQuantity);
            tvDate = itemView.findViewById(R.id.tvEntryDate);
            btnDelete = itemView.findViewById(R.id.btnDeleteEntry);
        }
    }
}
