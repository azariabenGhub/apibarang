package com.example.apibarang;

import android.os.Parcel;
import android.os.Parcelable;

public class Barang implements Parcelable {
    private String _id;
    private String nama_barang;
    private int harga;
    private int stok;
    private String deskripsi;

    // Constructor kosong (wajib untuk Gson/Retrofit)
    public Barang() {}

    // Constructor untuk inisialisasi cepat
    public Barang(String nama_barang, int harga, int stok, String deskripsi) {
        this.nama_barang = nama_barang;
        this.harga = harga;
        this.stok = stok;
        this.deskripsi = deskripsi;
    }

    // Constructor untuk Parcelable (jangan diubah)
    protected Barang(Parcel in) {
        _id = in.readString();
        nama_barang = in.readString();
        harga = in.readInt();
        stok = in.readInt();
        deskripsi = in.readString();
    }

    // Parcelable Creator (wajib)
    public static final Creator<Barang> CREATOR = new Creator<Barang>() {
        @Override
        public Barang createFromParcel(Parcel in) {
            return new Barang(in);
        }

        @Override
        public Barang[] newArray(int size) {
            return new Barang[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(_id);
        dest.writeString(nama_barang);
        dest.writeInt(harga);
        dest.writeInt(stok);
        dest.writeString(deskripsi);
    }

    // ================== GETTER & SETTER ==================
    public String getId() { return _id; }
    public String getNamaBarang() { return nama_barang; }
    public int getHarga() { return harga; }
    public int getStok() { return stok; }
    public String getDeskripsi() { return deskripsi; }

    public void setId(String _id) { this._id = _id; }
    public void setNamaBarang(String nama_barang) { this.nama_barang = nama_barang; }
    public void setHarga(int harga) { this.harga = harga; }
    public void setStok(int stok) { this.stok = stok; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}