package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BarangAdapter
        extends RecyclerView.Adapter<BarangAdapter.ViewHolder> {

    Context context;
    ArrayList<Barang> list;

    public BarangAdapter(
            Context context,
            ArrayList<Barang> list) {

        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_barang,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Barang barang = list.get(position);

        holder.tvNamaBarang.setText(
                barang.getKategori()
        );

        holder.tvMerk.setText(
                "Merk : " + barang.getMerk()
        );

        holder.tvSpesifikasi.setText(
                barang.getSpesifikasi()
        );

        // Satuan
        holder.satuan.setText(
                "Satuan : " +
                        (barang.getSatuan() == null
                                ? "-"
                                : barang.getSatuan())
        );

        // Tanggal Masuk
        holder.tanggal.setText(
                "Tanggal Masuk : " +
                        (barang.getTanggal_masuk() == null
                                ? "-"
                                : barang.getTanggal_masuk())
        );

        // Opening
        holder.opening.setText(
                "Opening : " +
                        (barang.getOpening_balance_qty() == null
                                ? "0"
                                : barang.getOpening_balance_qty())
        );

        // Received
        holder.received.setText(
                "Received : " +
                        (barang.getQty_received() == null
                                ? "0"
                                : barang.getQty_received())
        );

        // Issued
        holder.issued.setText(
                "Issued : " +
                        (barang.getQty_issued() == null
                                ? "0"
                                : barang.getQty_issued())
        );

        // Stok
        holder.stok.setText(
                "Stok Tersedia : "
                        + (barang.getStock_balance_qty() == null
                        ? "0"
                        : barang.getStock_balance_qty())
                        + " "
                        + (barang.getSatuan() == null
                        ? ""
                        : barang.getSatuan())
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNamaBarang;
        TextView tvMerk;
        TextView tvSpesifikasi;

        TextView satuan;
        TextView tanggal;
        TextView stok;

        TextView opening;
        TextView received;
        TextView issued;

        public ViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvNamaBarang =
                    itemView.findViewById(
                            R.id.tvNamaBarang);

            tvMerk =
                    itemView.findViewById(
                            R.id.tvMerk);

            tvSpesifikasi =
                    itemView.findViewById(
                            R.id.tvSpesifikasi);

            satuan =
                    itemView.findViewById(
                            R.id.txtSatuan);

            tanggal =
                    itemView.findViewById(
                            R.id.txtTanggal);

            stok =
                    itemView.findViewById(
                            R.id.txtStok);

            opening =
                    itemView.findViewById(
                            R.id.txtOpening);

            received =
                    itemView.findViewById(
                            R.id.txtReceived);

            issued =
                    itemView.findViewById(
                            R.id.txtIssued);
        }
    }
}