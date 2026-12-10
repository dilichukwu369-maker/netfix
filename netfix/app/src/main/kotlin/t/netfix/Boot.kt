package t.netfix

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.VpnService

class Boot : BroadcastReceiver() {
    override fun onReceive(c: Context, i: Intent) {
        // prepare() returns null once consent was granted, so this is silent
        if (VpnService.prepare(c) == null)
            c.startForegroundService(Intent(c, Net::class.java))
    }
}
