package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.RequestBarang;

import java.util.List;

public class DetailBarangAdapter
        extends RecyclerView.Adapter<DetailBarangAdapter.ViewHolder> {

    private final List<RequestBarang> list;

    public DetailBarangAdapter(List<RequestBarang> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNamaBarang;
        TextView tvJumlah;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNamaBarang =
                    itemView.findViewById(
                            R.id.tvNamaBarang
                    );

            tvJumlah =
                    itemView.findViewById(
                            R.id.tvJumlah
                    );
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(
                                parent.getContext())
                        .inflate(
                                R.layout.item_detail_barang,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        RequestBarang item =
                list.get(position);

        holder.tvNamaBarang.setText(
                item.getNama_barang()
        );

        holder.tvJumlah.setText(
                item.getJumlah() + " pcs"
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}