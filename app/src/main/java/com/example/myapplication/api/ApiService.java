package com.example.myapplication.api;

import com.example.myapplication.Barang;
import com.example.myapplication.BarangResponse;
import com.example.myapplication.data.DashboardGudangResponse;
import com.example.myapplication.data.DashboardKaryawanResponse;
import com.example.myapplication.data.DefaultResponse;
import com.example.myapplication.data.DetailPenerimaanResponse;
import com.example.myapplication.data.LaporanResponse;
import com.example.myapplication.data.Notifikasi;
import com.example.myapplication.data.Pesanan;
import com.example.myapplication.data.PesananSelesaiResponse;
import com.example.myapplication.data.RequestBarang;
import com.example.myapplication.data.RequestGroup;
import com.example.myapplication.data.ScanPesananResponse;
import com.example.myapplication.data.TambahBarangResponse;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @FormUrlEncoded
    @POST("request_barang.php")
    Call<ResponseBody> kirimRequest(
            @Field("id_user") String idUser,
            @Field("id_barang") String idBarang,
            @Field("jumlah") String jumlah
    );

    @GET("dashboard_karyawan.php")
    Call<DashboardKaryawanResponse> getDashboardKaryawan(
            @Query("id_user") String idUser
    );

    @GET("laporan_inventory.php")
    Call<LaporanResponse> getLaporanInventory(
            @Query("status") String status,
            @Query("tanggal") String tanggal
    );

    @GET("get_notifikasi.php")
    Call<List<Notifikasi>> getNotifikasiByStatus(

            @Query("id_user")
            String idUser,

            @Query("role")
            String role,

            @Query("status")
            String status
    );

    @GET("dashboard_gudang.php")
    Call<DashboardGudangResponse> getDashboardGudang();

    @FormUrlEncoded
    @POST("simpan_penerimaan.php")
    Call<DefaultResponse> simpanPenerimaan(
            @Field("id_request") String idRequest,
            @Field("tanggal") String tanggal,
            @Field("penerima") String penerima,
            @Field("jumlah") String jumlah,
            @Field("catatan") String catatan
    );

    @FormUrlEncoded
    @POST("tambah_barang.php")
    Call<DefaultResponse> tambahBarang(

            @Field("nama_barang")
            String namaBarang,

            @Field("satuan")
            String satuan,

            @Field("tanggal_masuk")
            String tanggalMasuk,

            @Field("jumlah_masuk")
            String jumlahMasuk,

            @Field("penerima")
            String penerima,

            @Field("catatan")
            String catatan
    );

    @FormUrlEncoded
    @POST("simpan_barang.php")
    Call<ResponseBody> simpanBarang(
            @Field("id_barang") String idBarang,
            @Field("jumlah") String jumlah,
            @Field("tanggal") String tanggal
    );

    @GET("get_detail_penerimaan.php")
    Call<DetailPenerimaanResponse> getDetailPenerimaan();

    @FormUrlEncoded
    @POST("update_status_request.php")
    Call<DefaultResponse> updateStatusRequest(

            @Field("id_request")
            String idRequest,

            @Field("status")
            String status
    );

    @FormUrlEncoded
    @POST("update_status_pesanan.php")
    Call<DefaultResponse> updateStatusPesanan(

            @Field("id_pesanan")
            String idPesanan,

            @Field("status")
            String status
    );

    @FormUrlEncoded
    @POST("simpan_pengeluaran.php")
    Call<DefaultResponse> simpanPengeluaran(

            @Field("id_request")
            String idRequest,

            @Field("id_barang")
            String idBarang,

            @Field("jumlah")
            String jumlah,

            @Field("catatan")
            String catatan
    );

    @GET("get_barang.php")
    Call<List<Barang>> getBarang();

    @FormUrlEncoded
    @POST("update_request_disetujui.php")
    Call<DefaultResponse> setujuiRequest(
            @Field("id_request") String idRequest
    );
    @FormUrlEncoded
    @POST("update_request_ditolak.php")
    Call<DefaultResponse> tolakRequest(
            @Field("id_request") String idRequest,
            @Field("alasan") String alasan
    );

    @FormUrlEncoded
    @POST("simpan_pesanan.php")
    Call<DefaultResponse> simpanPesanan(

            @Field("vendor")
            String vendor,

            @Field("alamat_vendor")
            String alamatVendor,

            @Field("email_vendor")
            String emailVendor,

            @Field("wa_vendor")
            String waVendor,

            @Field("id_barang")
            String idBarang,

            @Field("jumlah")
            String jumlah,

            @Field("pemesan")
            String pemesan,

            @Field("alamat_pemesan")
            String alamatPemesan,

            @Field("tanggal_pesan")
            String tanggalPesan,

            @Field("estimasi_kirim")
            String estimasiKirim
    );

    @GET("get_pesanan.php")
    Call<List<Pesanan>> getPesanan();

    @FormUrlEncoded
    @POST("get_detail_pesanan_selesai.php")
    Call<PesananSelesaiResponse> getDetailPesananSelesai(
            @Field("id_request") String idRequest
    );

    @FormUrlEncoded
    @POST("checkout_request.php")
    Call<DefaultResponse> checkoutRequest(

            @Field("id_user")
            String idUser,

            @Field("kode_request")
            String kodeRequest,

            @Field("items")
            String items
    );

    @GET("get_request.php")
    Call<List<RequestBarang>> getRequestByStatus(
            @Query("status") String status
    );

    @GET("get_request_group.php")
    Call<List<RequestGroup>> getRequestGroup(
            @Query("status") String status
    );

    @GET("get_detail_request.php")
    Call<List<RequestBarang>> getDetailRequest(
            @Query("kode_request")
            String kodeRequest
    );



    @GET("get_pesanan_dashboard.php")
    Call<List<Pesanan>> getPesananDashboard();

    @GET("get_slow_moving.php")
    Call<List<Barang>> getSlowMoving();

    @GET("get_stok_kritis.php")
    Call<List<Barang>> getStokKritis();

    @GET("get_barang_by_id.php")
    Call<BarangResponse> getBarangById(
            @Query("id_barang")
            String idBarang
    );

    @FormUrlEncoded
    @POST("simpan_barang_masuk.php")
    Call<DefaultResponse> simpanBarangMasuk(

            @Field("id_barang")
            String idBarang,

            @Field("tanggal_masuk")
            String tanggalMasuk,

            @Field("jumlah")
            String jumlah,

            @Field("penerima")
            String penerima,

            @Field("catatan")
            String catatan
    );







    // ── Scan QR: cek pesanan berdasarkan kode_pesanan ────────────────────────
    @GET("scan_terima_pesanan.php")
    Call<ScanPesananResponse> cekScanPesanan(
            @Query("kode") String kode
    );

    // ── Scan QR: konfirmasi penerimaan ───────────────────────────────────────
    @FormUrlEncoded
    @POST("scan_terima_pesanan.php")
    Call<DefaultResponse> konfirmasiScanPesanan(
            @Field("kode_pesanan") String kodePesanan,
            @Field("penerima")     String penerima,
            @Field("catatan")      String catatan
    );

}