package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StokKritisAdapter
        extends RecyclerView.Adapter<StokKritisAdapter.ViewHolder> {

    private List<Barang> list;

    public StokKritisAdapter(List<Barang> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNama;
        TextView tvStok;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama =
                    itemView.findViewById(R.id.tvNama);

            tvStok =
                    itemView.findViewById(R.id.tvStok);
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
                                R.layout.item_stok_kritis,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Barang item = list.get(position);

        holder.tvNama.setText(
                item.getNama_barang()
        );

        String stok =
                item.getStock_balance_qty();

        String satuan =
                item.getSatuan();

        holder.tvStok.setText(
                "Stok : " +
                        stok +
                        " " +
                        satuan
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

}
