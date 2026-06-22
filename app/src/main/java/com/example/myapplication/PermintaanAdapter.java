package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.RequestBarang;

import java.util.List;

public class PermintaanAdapter
        extends RecyclerView.Adapter<PermintaanAdapter.ViewHolder> {

    Context context;
    List<RequestBarang> list;

    public PermintaanAdapter(
            Context context,
            List<RequestBarang> list) {

        this.context = context;
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvUser;
        TextView tvBarang;
        TextView tvJumlah;
        TextView tvTanggal;
        TextView tvStatus;

        Button btnProses;

        public ViewHolder(View itemView) {
            super(itemView);

            tvUser = itemView.findViewById(R.id.tvUser);
            tvBarang = itemView.findViewById(R.id.tvBarang);
            tvJumlah = itemView.findViewById(R.id.tvJumlah);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            btnProses = itemView.findViewById(R.id.btnProses);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(context)
                        .inflate(
                                R.layout.item_permintaan,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position) {

        RequestBarang item = list.get(position);

        holder.tvUser.setText(item.getUsername() != null ? item.getUsername() : "User");

        holder.tvBarang.setText(item.getNama_barang());

        holder.tvJumlah.setText(item.getJumlah() + " pcs");

        holder.tvTanggal.setText(item.getTanggal() != null ? item.getTanggal() : "");

        holder.tvStatus.setText(
                item.getStatus()
        );

        holder.btnProses.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            context,
                            DetailPermintaanPetugasActivity.class
                    );

            // Pass id_request as kode_request so get_detail_request.php fetches exactly this item
            intent.putExtra(
                    "kode_request",
                    item.getId_request()
            );

            intent.putExtra(
                    "status",
                    item.getStatus()
            );

            intent.putExtra(
                    "total_barang",
                    "1"
            );

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}