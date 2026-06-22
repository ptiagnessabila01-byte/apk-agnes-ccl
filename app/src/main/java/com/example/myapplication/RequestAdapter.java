package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.RequestBarang;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.ViewHolder> {

    List<RequestBarang> list;

    public RequestAdapter(List<RequestBarang> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNamaUser,tvBarang,tvJumlah,tvTanggal,tvStatus;

        public ViewHolder(View itemView) {
            super(itemView);

            tvNamaUser = itemView.findViewById(R.id.tvUser);
            tvBarang = itemView.findViewById(R.id.tvBarang);
            tvJumlah = itemView.findViewById(R.id.tvJumlah);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_permintaan,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        RequestBarang item = list.get(position);

        holder.tvNamaUser.setText(item.getUsername());
        holder.tvBarang.setText(item.getNama_barang());
        holder.tvJumlah.setText(item.getJumlah()+" pcs");
        holder.tvTanggal.setText(item.getTanggal());
        holder.tvStatus.setText(item.getStatus());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}