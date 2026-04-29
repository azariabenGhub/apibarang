const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
require('dotenv').config();

const app = express();
app.use(cors());
app.use(express.json());

// 1. Koneksi ke MongoDB
mongoose.connect(process.env.MONGO_URI)
    .then(() => console.log("Terhubung ke MongoDB"))
    .catch(err => console.error("Gagal koneksi:", err));

// 2. Definisi Skema Barang
const barangSchema = new mongoose.Schema({
    nama_barang: String,
    harga: Number,
    stok: Number,
    deskripsi: String
});
const Barang = mongoose.model('Barang', barangSchema, 'barang');

// 3. Endpoint CRUD
// GET: Ambil semua data
app.get('/api/barang', async (req, res) => {
    const data = await Barang.find();
    res.json(data);
});

// POST: Tambah data baru
app.post('/api/barang', async (req, res) => {
    const baru = new Barang(req.body);
    await baru.save();
    res.json({ message: "Data berhasil ditambah", data: baru });
});

// PUT: Update data berdasarkan ID
app.put('/api/barang/:id', async (req, res) => {
    const update = await Barang.findByIdAndUpdate(req.params.id, req.body, { new: true });
    res.json(update);
});

// DELETE: Hapus data
app.delete('/api/barang/:id', async (req, res) => {
    await Barang.findByIdAndDelete(req.params.id);
    res.json({ message: "Data berhasil dihapus" });
});

// Jalankan Server
const PORT = process.env.PORT || 5000;
app.listen(PORT, () => console.log(`Server jalan di port ${PORT}`));