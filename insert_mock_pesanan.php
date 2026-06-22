<?php
include 'koneksi.php';

$sql1 = "INSERT INTO pesanan (kode_pesanan, vendor, alamat_vendor, email_vendor, wa_vendor, id_barang, jumlah, pemesan, alamat_pemesan, tanggal_pesan, estimasi_kirim, status)
VALUES ('PO-001', 'PT Maju Jaya', 'Jl. Merdeka No. 10', 'maju@jaya.com', '08123456789', 584, 50, 'admin', 'Gudang Utama', '2026-06-16', '2026-06-20', 'sedang dipesan')";

$sql2 = "INSERT INTO pesanan (kode_pesanan, vendor, alamat_vendor, email_vendor, wa_vendor, id_barang, jumlah, pemesan, alamat_pemesan, tanggal_pesan, estimasi_kirim, status)
VALUES ('PO-002', 'CV Makmur Sejahtera', 'Jl. Sudirman No. 25', 'info@makmursejahtera.com', '08777654321', 591, 100, 'admin', 'Gudang Utama', '2026-06-17', '2026-06-22', 'sedang dipesan')";

if(mysqli_query($conn, $sql1) && mysqli_query($conn, $sql2)){
    echo "Mock orders inserted successfully!\n";
} else {
    echo "Error: " . mysqli_error($conn) . "\n";
}
?>
