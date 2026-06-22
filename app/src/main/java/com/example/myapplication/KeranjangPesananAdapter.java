package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.PesananItem;

import java.util.List;

public class KeranjangPesananAdapter
        extends RecyclerView.Adapter<KeranjangPesananAdapter.ViewHolder>{

    private List<PesananItem> list;

    public KeranjangPesananAdapter(List<PesananItem> list){
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvBarang;
        TextView tvJumlah;

        public ViewHolder(@NonNull View itemView){
            super(itemView);

            tvBarang =
                    itemView.findViewById(R.id.tvBarang);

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
                                R.layout.item_keranjang_pesanan,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        PesananItem item = list.get(position);

        holder.tvBarang.setText(
                item.getNamaBarang()
        );

        holder.tvJumlah.setText(
                "Jumlah : " + item.getJumlah()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}