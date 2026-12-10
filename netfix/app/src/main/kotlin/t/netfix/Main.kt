package t.netfix

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.Bundle

class Main : Activity() {
    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        if (Build.VERSION.SDK_INT >= 33)
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 9)
        val consent = VpnService.prepare(this)
        if (consent != null) startActivityForResult(consent, 1) else go()
    }

    override fun onActivityResult(req: Int, res: Int, d: Intent?) { go() }

    private fun go() {
        startForegroundService(Intent(this, Net::class.java))
        finish()
    }
}
