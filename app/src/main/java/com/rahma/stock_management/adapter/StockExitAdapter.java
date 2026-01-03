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

import com.rahma.stock_management.EditStockExitActivity;
import com.rahma.stock_management.R;
import com.rahma.stock_management.data.StockExitData;
import com.rahma.stock_management.model.StockExit;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class StockExitAdapter extends RecyclerView.Adapter<StockExitAdapter.ViewHolder> {

    private final Context context;
    private final StockExitData data = StockExitData.getInstance();
    private final SimpleDateFormat sdf =
            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public StockExitAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_stock_exit, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StockExit exit = data.getStockExits().get(position);

        holder.tvProduct.setText(exit.getProduct().getName());
        holder.tvUser.setText(exit.getUser().getName());
        holder.tvQuantity.setText("Quantity: " + exit.getQuantity());
        holder.tvDate.setText("Date: " + sdf.format(exit.getDate()));


        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditStockExitActivity.class);
            intent.putExtra("position", holder.getAdapterPosition());
            context.startActivity(intent);
        });


        holder.btnDelete.setOnClickListener(v ->
                new AlertDialog.Builder(context)
                        .setTitle("Delete Stock Exit")
                        .setMessage("Are you sure?")
                        .setPositiveButton("Yes", (d, w) -> {
                            int pos = holder.getAdapterPosition();
                            data.deleteStockExit(pos);
                            notifyItemRemoved(pos);
                            notifyItemRangeChanged(pos, getItemCount());
                        })
                        .setNegativeButton("No", null)
                        .show()
        );
    }

    @Override
    public int getItemCount() {
        return data.getStockExits().size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProduct, tvUser, tvQuantity, tvDate;
        View btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            tvProduct = itemView.findViewById(R.id.tvExitProduct);
            tvUser = itemView.findViewById(R.id.tvExitUser);
            tvQuantity = itemView.findViewById(R.id.tvExitQuantity);
            tvDate = itemView.findViewById(R.id.tvExitDate);
            btnDelete = itemView.findViewById(R.id.btnDeleteExit);
        }
    }
}
