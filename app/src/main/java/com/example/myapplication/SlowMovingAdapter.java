package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.Barang;

import com.example.myapplication.data.SlowMovingItem;

import java.util.List;

public class SlowMovingAdapter
        extends RecyclerView.Adapter<SlowMovingAdapter.ViewHolder> {

    List<Barang> list;

    public SlowMovingAdapter(
            List<Barang> list
    ){
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNama;

        public ViewHolder(View itemView) {

            super(itemView);

            tvNama =
                    itemView.findViewById(
                            R.id.tvNama
                    );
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
                        R.layout.item_slow_moving,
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

        Barang item = list.get(position);

        holder.tvNama.setText(
                item.getNama_barang()
        );
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}