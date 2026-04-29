package com.example.apibarang;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormBarangActivity extends AppCompatActivity {

    private EditText etNama, etHarga, etStok, etDeskripsi;
    private Button btnSimpan;
    private ApiService apiService;
    private String mode; // "tambah" atau "edit"
    private String barangId; // hanya untuk edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_barang);

        // Inisialisasi view
        etNama = findViewById(R.id.etNamaBarang);
        etHarga = findViewById(R.id.etHarga);
        etStok = findViewById(R.id.etStok);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Siapkan ApiService
        apiService = RetrofitClient.getClient().create(ApiService.class);

        // Ambil data dari Intent
        Intent intent = getIntent();
        mode = intent.getStringExtra("mode");

        if ("edit".equals(mode)) {
            // Mode Edit: ambil data Barang yang dikirim
            Barang barang = intent.getParcelableExtra("barang");
            if (barang != null) {
                barangId = barang.getId();
                etNama.setText(barang.getNamaBarang());
                etHarga.setText(String.valueOf(barang.getHarga()));
                etStok.setText(String.valueOf(barang.getStok()));
                etDeskripsi.setText(barang.getDeskripsi());
                setTitle("Edit Barang");
                btnSimpan.setText("Update"); // Ubah teks tombol
            }
        } else {
            // Mode Tambah
            setTitle("Tambah Barang");
            btnSimpan.setText("Simpan");
        }

        // Aksi tombol Simpan/Update
        btnSimpan.setOnClickListener(v -> simpanData());
    }

    private void simpanData() {
        String nama = etNama.getText().toString().trim();
        String hargaStr = etHarga.getText().toString().trim();
        String stokStr = etStok.getText().toString().trim();
        String deskripsi = etDeskripsi.getText().toString().trim();

        if (nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
            Toast.makeText(this, "Nama, Harga, dan Stok wajib diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        int harga = Integer.parseInt(hargaStr);
        int stok = Integer.parseInt(stokStr);

        Barang barang = new Barang(nama, harga, stok, deskripsi);

        if ("edit".equals(mode) && barangId != null) {
            // Update
            apiService.updateBarang(barangId, barang).enqueue(new Callback<Barang>() {
                @Override
                public void onResponse(Call<Barang> call, Response<Barang> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(FormBarangActivity.this, "Data berhasil diupdate", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(FormBarangActivity.this, "Gagal update", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Barang> call, Throwable t) {
                    Toast.makeText(FormBarangActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            // Tambah baru
            apiService.tambahBarang(barang).enqueue(new Callback<Barang>() {
                @Override
                public void onResponse(Call<Barang> call, Response<Barang> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(FormBarangActivity.this, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(FormBarangActivity.this, "Gagal menambah", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Barang> call, Throwable t) {
                    Toast.makeText(FormBarangActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}