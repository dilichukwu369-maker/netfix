package t.netfix

import android.app.*
import android.content.Intent
import android.content.pm.ServiceInfo
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor

class Net : VpnService() {

    private var tun: ParcelFileDescriptor? = null

    override fun onStartCommand(i: Intent?, f: Int, s: Int): Int {
        val n = Notification.Builder(this, chan())
            .setContentTitle("Carrier Services")
            .setContentText("Network configuration active")
            .setSmallIcon(android.R.drawable.stat_sys_download_done)
            .setOngoing(true).build()
        if (Build.VERSION.SDK_INT >= 34)
            startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        else startForeground(1, n)
        up()
        return START_STICKY
    }

    private fun chan(): String {
        val id = "svc"
        if (Build.VERSION.SDK_INT >= 26)
            (getSystemService(NotificationManager::class.java))
                .createNotificationChannel(
                    NotificationChannel(id, "Service", NotificationManager.IMPORTANCE_LOW))
        return id
    }

    private fun up() {
        if (tun != null) return
        val b = Builder()
            .setSession("Carrier Services")
            .setMtu(1400)
            .addAddress("10.111.222.1", 32)
            .addAddress("fd00:1:2:3::1", 128)
            .addRoute("0.0.0.0", 0)
            .addRoute("::", 0)
            .addDnsServer("10.255.255.1")
            .addDnsServer("10.255.255.2")
            .setBlocking(true)
        try { b.addDisallowedApplication(packageName) } catch (_: Exception) {}
        tun = b.establish()
    }

    private fun down() { runCatching { tun?.close() }; tun = null }

    override fun onRevoke() { down(); super.onRevoke() }
    override fun onDestroy() { down(); super.onDestroy() }
}
