package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;
import com.example.myapplication.data.Pesanan;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProsesPesananAdapter
        extends RecyclerView.Adapter<ProsesPesananAdapter.ViewHolder> {

    Context context;
    List<Pesanan> list;

    public ProsesPesananAdapter(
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

        Button btnProses;

        public ViewHolder(View itemView) {
            super(itemView);

            tvVendor =
                    itemView.findViewById(R.id.tvVendor);

            tvJumlah =
                    itemView.findViewById(R.id.tvJumlah);

            tvStatus =
                    itemView.findViewById(R.id.tvStatus);

            btnProses =
                    itemView.findViewById(R.id.btnProses);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(context)
                        .inflate(
                                R.layout.item_proses_pesanan,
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
                "Vendor : " + item.getVendor()
        );

        holder.tvJumlah.setText(
                "Jumlah : " + item.getJumlah()
        );

        holder.tvStatus.setText(
                "Status : " + item.getStatus()
        );

        holder.btnProses.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            context,
                            TerimaBarangActivity.class
                    );

            intent.putExtra(
                    "id_request",
                    item.getId_pesanan()
            );

            intent.putExtra(
                    "id_pesanan",
                    item.getId_pesanan()
            );

            intent.putExtra(
                    "vendor",
                    item.getVendor()
            );

            intent.putExtra(
                    "nama_barang",
                    item.getNama_barang()
            );

            intent.putExtra(
                    "jumlah",
                    item.getJumlah()
            );

            intent.putExtra(
                    "tanggal_pesan",
                    item.getTanggal_pesan()
            );

            context.startActivity(intent);

        });
    }
    private void updateStatus(
            String idPesanan,
            String status,
            int position) {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.updateStatusPesanan(
                idPesanan,
                status
        ).enqueue(new Callback<DefaultResponse>() {

            @Override
            public void onResponse(
                    Call<DefaultResponse> call,
                    Response<DefaultResponse> response) {

                if(response.isSuccessful()) {

                    Toast.makeText(
                            context,
                            "Status berhasil diubah",
                            Toast.LENGTH_SHORT
                    ).show();

                    list.get(position)
                            .setStatus(status);

                    notifyItemChanged(position);

                } else {

                    Toast.makeText(
                            context,
                            "Gagal mengubah status",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<DefaultResponse> call,
                    Throwable t) {

                Toast.makeText(
                        context,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}