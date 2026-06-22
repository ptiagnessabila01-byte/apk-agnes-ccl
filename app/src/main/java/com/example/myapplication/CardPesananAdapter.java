package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.PesananItem;

import java.util.List;

public class CardPesananAdapter
        extends RecyclerView.Adapter<CardPesananAdapter.ViewHolder>{

    List<PesananItem> list;

    public CardPesananAdapter(List<PesananItem> list){
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder{

        TextView tvNamaBarang;
        TextView tvJumlah;

        public ViewHolder(View itemView){
            super(itemView);

            tvNamaBarang =
                    itemView.findViewById(R.id.tvNamaBarang);

            tvJumlah =
                    itemView.findViewById(R.id.tvJumlah);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_cart_pesanan,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position) {

        PesananItem item = list.get(position);

        holder.tvNamaBarang.setText(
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