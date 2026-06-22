package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.CartItem;

import java.util.List;

public class CheckoutAdapter
        extends RecyclerView.Adapter<CheckoutAdapter.ViewHolder> {

    List<CartItem> list;

    public CheckoutAdapter(List<CartItem> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNamaBarang;
        TextView tvJumlah;

        public ViewHolder(View itemView) {
            super(itemView);

            tvNamaBarang =
                    itemView.findViewById(R.id.tvNamaBarang);

            tvJumlah =
                    itemView.findViewById(R.id.tvJumlah);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_checkout,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        CartItem item = list.get(position);

        holder.tvNamaBarang.setText(
                item.getNamaBarang()
        );

        holder.tvJumlah.setText(
                item.getJumlah()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
