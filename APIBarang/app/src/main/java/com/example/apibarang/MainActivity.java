package com.example.apibarang;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements BarangAdapter.OnItemActionListener {

    private RecyclerView rvBarang;
    private BarangAdapter adapter;
    private FloatingActionButton fabTambah;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvBarang = findViewById(R.id.rvBarang);
        fabTambah = findViewById(R.id.fabTambah);

        rvBarang.setLayoutManager(new LinearLayoutManager(this));
        apiService = RetrofitClient.getClient().create(ApiService.class);

        fabTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormBarangActivity.class);
            intent.putExtra("mode", "tambah");
            startActivityForResult(intent, 1);
        });

        tampilDataBarang();
    }

    private void tampilDataBarang() {
        apiService.getSemuaBarang().enqueue(new Callback<List<Barang>>() {
            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Barang> listBarang = response.body();
                    adapter = new BarangAdapter(listBarang, MainActivity.this);
                    rvBarang.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal ambil data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onEdit(Barang barang) {
        Intent intent = new Intent(MainActivity.this, FormBarangActivity.class);
        intent.putExtra("mode", "edit");
        intent.putExtra("barang", barang);
        startActivityForResult(intent, 1);
    }

    @Override
    public void onDelete(Barang barang, int position) {
        apiService.hapusBarang(barang.getId()).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    adapter.removeItem(position);
                    Toast.makeText(MainActivity.this, "Data dihapus", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Gagal menghapus", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            tampilDataBarang(); // Refresh data setelah tambah/edit
        }
    }
}