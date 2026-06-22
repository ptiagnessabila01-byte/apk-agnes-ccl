package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.Pesanan;

import java.util.List;

public class PesananAdapter
        extends RecyclerView.Adapter<PesananAdapter.ViewHolder> {

    Context context;
    List<Pesanan> list;


    public PesananAdapter(
            Context context,
            List<Pesanan> list) {

        this.context = context;
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvVendor;
        TextView tvJumlah;
        TextView tvStatus;
        TextView tvPemesan;
        TextView tvAlamatVendor;
        TextView tvTanggalPesan;
        TextView tvEstimasi;

        public ViewHolder(View itemView) {
            super(itemView);

            tvVendor =
                    itemView.findViewById(R.id.tvVendor);

            tvJumlah =
                    itemView.findViewById(R.id.tvJumlah);

            tvStatus =
                    itemView.findViewById(R.id.tvStatus);

            tvPemesan =
                    itemView.findViewById(R.id.tvPemesan);

            tvAlamatVendor =
                    itemView.findViewById(R.id.tvAlamatVendor);

            tvTanggalPesan =
                    itemView.findViewById(R.id.tvTanggalPesan);

            tvEstimasi =
                    itemView.findViewById(R.id.tvEstimasi);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(context)
                        .inflate(
                                R.layout.item_pesanan,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position) {

        Pesanan item = list.get(position);

        holder.tvVendor.setText(
                item.getVendor()
        );

        holder.tvJumlah.setText(
                item.getJumlah()
        );

        holder.tvStatus.setText(
                item.getStatus()
        );

        holder.tvVendor.setText(
                "Vendor : " + item.getVendor()
        );

        holder.tvPemesan.setText(
                "Pemesan : " + item.getPemesan()
        );

        holder.tvAlamatVendor.setText(
                "Alamat Vendor : " +
                        item.getAlamat_vendor()
        );

        holder.tvJumlah.setText(
                "Jumlah : " +
                        item.getJumlah()
        );

        holder.tvTanggalPesan.setText(
                "Tanggal Pesan : " +
                        item.getTanggal_pesan()
        );

        holder.tvEstimasi.setText(
                "Estimasi Kirim : " +
                        item.getEstimasi_kirim()
        );

        holder.tvStatus.setText(
                "Status : " +
                        item.getStatus()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}