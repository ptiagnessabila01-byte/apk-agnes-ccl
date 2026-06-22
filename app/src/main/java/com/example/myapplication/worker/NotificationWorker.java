package com.example.myapplication.worker;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.example.myapplication.DashboardAdminActivity;
import com.example.myapplication.DashboardGudangActivity;
import com.example.myapplication.NotificationActivity;
import com.example.myapplication.R;
import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.Notifikasi;
import com.example.myapplication.Barang;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class NotificationWorker extends Worker {

    private static final String CHANNEL_ID = "warehouse_channel";
    private static final String TAG = "NotificationWorker";

    public NotificationWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        Log.d(TAG, "doWork: Checking for new notifications...");
        Context context = getApplicationContext();

        SharedPreferences sp = context.getSharedPreferences("USER", Context.MODE_PRIVATE);
        String idUser = sp.getString("id_user", "");
        String role = sp.getString("role", "");

        if (idUser.isEmpty()) {
            return Result.success();
        }

        ApiService api = ApiClient.getClient().create(ApiService.class);
        Call<List<Notifikasi>> call = api.getNotifikasiByStatus(idUser, role, "");

        try {
            Response<List<Notifikasi>> response = call.execute(); // Synchronous call for Worker
            if (response.isSuccessful() && response.body() != null) {
                List<Notifikasi> notifikasiList = response.body();

                if (!notifikasiList.isEmpty()) {
                    // Get the latest notification (it's ordered by DESC in PHP)
                    Notifikasi latestNotif = notifikasiList.get(0);
                    
                    String notifKey = latestNotif.getId_request() + "_" + latestNotif.getStatus();
                    String lastNotifKey = sp.getString("last_notif_key", "");

                    if (!notifKey.equals(lastNotifKey)) {
                        // This is a new notification!
                        showNotification(latestNotif);
                        
                        // Save this as the last notified
                        sp.edit().putString("last_notif_key", notifKey).apply();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            // Don't return retry here yet, we still need to check Stok Kritis
        }

        if ("admin".equals(role) || "gudang".equals(role)) {
            Call<List<Barang>> callStok = api.getStokKritis();
            try {
                Response<List<Barang>> responseStok = callStok.execute();
                if (responseStok.isSuccessful() && responseStok.body() != null) {
                    List<Barang> stokKritisList = responseStok.body();
                    
                    if (!stokKritisList.isEmpty()) {
                        StringBuilder sb = new StringBuilder("stok_");
                        for (Barang b : stokKritisList) {
                            sb.append(b.getId_barang()).append("_");
                        }
                        String stokKey = sb.toString();
                        String lastStokKey = sp.getString("last_stok_key", "");

                        if (!stokKey.equals(lastStokKey)) {
                            showStokKritisNotification(stokKritisList, role);
                            sp.edit().putString("last_stok_key", stokKey).apply();
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return Result.success();
    }

    private void showNotification(Notifikasi notifikasi) {
        Context context = getApplicationContext();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        // Create the NotificationChannel, but only on API 26+ because
        // the NotificationChannel class is new and not in the support library
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Pemberitahuan Warehouse";
            String description = "Channel untuk notifikasi permintaan barang";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            // Register the channel with the system
            notificationManager.createNotificationChannel(channel);
        }

        // Create an explicit intent for an Activity in your app
        Intent intent = new Intent(context, NotificationActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        String title = "Status Permintaan: " + notifikasi.getStatus();
        String message = "Permintaan untuk " + notifikasi.getNama_barang() + " saat ini " + notifikasi.getStatus();

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher) // Use the app's launcher icon or a custom icon
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        // notificationId is a unique int for each notification that you must define
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }

    private void showStokKritisNotification(List<Barang> stokKritisList, String role) {
        Context context = getApplicationContext();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Pemberitahuan Warehouse";
            String description = "Channel untuk notifikasi peringatan sistem";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            notificationManager.createNotificationChannel(channel);
        }

        Intent intent;
        if ("admin".equals(role)) {
            intent = new Intent(context, DashboardAdminActivity.class);
        } else {
            intent = new Intent(context, DashboardGudangActivity.class);
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 1, intent, PendingIntent.FLAG_IMMUTABLE);

        int count = stokKritisList.size();
        String namaBarang = stokKritisList.get(0).getNama_barang();
        String title = "⚠️ Peringatan Stok Kritis!";
        String message = count == 1 
                ? "Stok " + namaBarang + " menipis. Segera periksa!" 
                : "Ada " + count + " barang (termasuk " + namaBarang + ") yang masuk daftar stok kritis.";

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        // Gunakan ID unik untuk stok kritis (misalnya 2001) agar tidak menimpa notifikasi permintaan
        notificationManager.notify(2001, builder.build());
    }
}
