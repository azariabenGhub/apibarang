package com.example.apibarang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.BarangViewHolder> {

    private List<Barang> barangList;
    private OnItemActionListener listener;

    // Interface untuk aksi edit & delete
    public interface OnItemActionListener {
        void onEdit(Barang barang);
        void onDelete(Barang barang, int position);
    }

    public BarangAdapter(List<Barang> barangList, OnItemActionListener listener) {
        this.barangList = barangList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BarangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_barang, parent, false);
        return new BarangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BarangViewHolder holder, int position) {
        Barang barang = barangList.get(position);
        holder.tvNama.setText(barang.getNamaBarang());
        holder.tvHarga.setText("Harga: Rp " + barang.getHarga());
        holder.tvStok.setText("Stok: " + barang.getStok());

        // Klik tombol Edit
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(barang);
            }
        });

        // Klik tombol Hapus
        holder.btnHapus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(barang, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return barangList.size();
    }

    // Method untuk menghapus item dari list setelah delete sukses
    public void removeItem(int position) {
        if (position >= 0 && position < barangList.size()) {
            barangList.remove(position);
            notifyItemRemoved(position);
        }
    }

    class BarangViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHarga, tvStok;
        ImageButton btnEdit, btnHapus;

        public BarangViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaBarang);
            tvHarga = itemView.findViewById(R.id.tvHargaBarang);
            tvStok = itemView.findViewById(R.id.tvStokBarang);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }
}