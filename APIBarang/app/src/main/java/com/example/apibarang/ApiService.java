package com.example.apibarang;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {
    @GET("api/barang")
    Call<List<Barang>> getSemuaBarang();

    // Tambah data
    @POST("api/barang")
    Call<Barang> tambahBarang(@Body Barang barang);

    // Update data (id dikirim lewat URL, body berisi data baru)
    @PUT("api/barang/{id}")
    Call<Barang> updateBarang(@Path("id") String id, @Body Barang barang);

    // Hapus data
    @DELETE("api/barang/{id}")
    Call<Void> hapusBarang(@Path("id") String id);
}