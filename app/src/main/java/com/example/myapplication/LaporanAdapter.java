package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.LaporanInventory;

import java.util.List;

public class LaporanAdapter
        extends RecyclerView.Adapter<LaporanAdapter.ViewHolder> {

    private List<LaporanInventory> list;

    public LaporanAdapter(List<LaporanInventory> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView nama;
        TextView qty;
        TextView tanggal;
        TextView status;

        public ViewHolder(View itemView) {
            super(itemView);

            nama =
                    itemView.findViewById(R.id.tvNama);

            qty =
                    itemView.findViewById(R.id.tvQty);

            tanggal =
                    itemView.findViewById(R.id.tvTanggal);

            status =
                    itemView.findViewById(R.id.tvStatus);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType
    ) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_laporan,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position
    ) {

        LaporanInventory item =
                list.get(position);

        holder.nama.setText(
                item.getNama_barang() == null
                        ? "-"
                        : item.getNama_barang()
        );

        holder.qty.setText(
                item.getJumlah()
        );

        holder.tanggal.setText(
                item.getTanggal()
        );

        holder.status.setText(
                item.getStatus()
        );

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}