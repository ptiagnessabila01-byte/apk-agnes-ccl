package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.Notifikasi;

import java.util.List;

public class NotifikasiAdapter
        extends RecyclerView.Adapter<NotifikasiAdapter.ViewHolder> {

    List<Notifikasi> list;

    public NotifikasiAdapter(List<Notifikasi> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvJudul, tvIsi, tvTanggal;

        public ViewHolder(View itemView) {
            super(itemView);

            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvIsi = itemView.findViewById(R.id.tvIsi);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_notifikasi,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position) {

        Notifikasi item = list.get(position);

        holder.tvJudul.setText(
                "Status Permintaan"
        );

        holder.tvIsi.setText(
                item.getNama_barang()
                        + "\nStatus : "
                        + item.getStatus()
        );

        holder.tvTanggal.setText(
                item.getTanggal()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}