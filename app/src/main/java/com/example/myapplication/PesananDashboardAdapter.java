package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.data.Pesanan;

import java.util.List;

public class PesananDashboardAdapter
        extends RecyclerView.Adapter<PesananDashboardAdapter.ViewHolder> {

    List<Pesanan> list;

    public PesananDashboardAdapter(List<Pesanan> list){
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvVendor;
        TextView tvJumlah;
        TextView tvStatus;

        public ViewHolder(View itemView) {

            super(itemView);

            tvVendor =
                    itemView.findViewById(R.id.tvVendor);

            tvJumlah =
                    itemView.findViewById(R.id.tvJumlah);

            tvStatus =
                    itemView.findViewById(R.id.tvStatus);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_dashboard_pesanan,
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
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}