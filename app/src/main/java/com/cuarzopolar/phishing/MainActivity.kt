package com.cuarzopolar.phishing

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.view.LayoutInflater
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.EditText
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.cuarzopolar.phishing.databinding.ActivityMainBinding
import com.cuarzopolar.phishing.network.ConnectionState
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var service: PhishingService? = null
    private var serviceBound = false
    private var pulseAnimator: ObjectAnimator? = null
    private var baseScale = 1f

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            val svc = (binder as PhishingService.LocalBinder).getService()
            service = svc
            serviceBound = true
            observeConnectionState()
            svc.onMessageReceived = { body, link ->
                runOnUiThread { showSmsPanel(body, link) }
            }
        }
        override fun onServiceDisconnected(name: ComponentName?) {
            service?.onMessageReceived = null
            serviceBound = false
            service = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() { /* bloqueado intencionadamente */ }
        })

        val svcIntent = Intent(this, PhishingService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(svcIntent)
        } else {
            startService(svcIntent)
        }
        bindService(svcIntent, serviceConnection, Context.BIND_AUTO_CREATE)

        binding.ivCuarzito.setOnClickListener { onCuarzitoTapped() }
        binding.ivCuarzito.post { applyFillScale(binding.ivCuarzito, 0.85f) }
        startPulseAnimation()

        binding.btnClose.setOnClickListener { hideSmsPanel() }
        binding.btnDelete.setOnClickListener { hideSmsPanel() }
        binding.tvFakeLink.setOnClickListener { onLinkTapped() }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }
    }

    private fun observeConnectionState() {
        val svc = service ?: return
        lifecycleScope.launch {
            svc.connectionState.collectLatest { state ->
                binding.ivCuarzito.setImageResource(
                    when (state) {
                        ConnectionState.CONNECTED    -> R.drawable.cuarzito_green
                        ConnectionState.CONNECTING   -> R.drawable.cuarzito_amber
                        ConnectionState.DISCONNECTED -> R.drawable.cuarzito_blue
                    }
                )
            }
        }
    }

    private fun showSmsPanel(body: String, link: String) {
        binding.tvMessageBody.text = body
        binding.tvFakeLink.text = link.ifEmpty { "Acceder ahora →" }
        binding.hackedOverlay.visibility = View.GONE
        binding.smsPanel.visibility = View.VISIBLE
    }

    private fun hideSmsPanel() {
        binding.smsPanel.visibility = View.GONE
    }

    private fun onLinkTapped() {
        binding.smsPanel.visibility = View.GONE
        binding.hackedOverlay.visibility = View.VISIBLE
        service?.sendLinkTapped()
    }

    private fun onCuarzitoTapped() {
        val svc = service ?: return
        if (svc.connectionState.value == ConnectionState.CONNECTED) return
        showConnectBottomSheet()
    }

    private fun showConnectBottomSheet() {
        val sheet = BottomSheetDialog(this)
        val sheetView = LayoutInflater.from(this).inflate(R.layout.bottom_sheet_connect, null)
        sheet.setContentView(sheetView)

        val etIp = sheetView.findViewById<EditText>(R.id.etIp)
        val prefs = getSharedPreferences("phishing_prefs", Context.MODE_PRIVATE)
        etIp.setText(prefs.getString("last_ip", ""))

        sheetView.findViewById<View>(R.id.btnConnect).setOnClickListener {
            val ip = etIp.text.toString().trim()
            if (ip.isNotEmpty()) {
                service?.connect(ip)
                sheet.dismiss()
            }
        }

        sheet.show()
    }

    private fun applyFillScale(iv: android.widget.ImageView, targetHeightFraction: Float) {
        val vw = iv.width.toFloat()
        val vh = iv.height.toFloat()
        val d = iv.drawable ?: return
        val imgW = d.intrinsicWidth.toFloat()
        val imgH = d.intrinsicHeight.toFloat()
        if (imgW <= 0f || imgH <= 0f) return
        val fitScale = minOf(vw / imgW, vh / imgH)
        val renderedH = imgH * fitScale
        val scale = (vh * targetHeightFraction) / renderedH
        baseScale = scale
        iv.scaleX = scale
        iv.scaleY = scale
        iv.translationX = vw * 0.08f
        pulseAnimator?.cancel()
        startPulseAnimation()
    }

    private fun startPulseAnimation() {
        pulseAnimator = ObjectAnimator.ofPropertyValuesHolder(
            binding.ivCuarzito,
            PropertyValuesHolder.ofFloat("scaleX", baseScale, baseScale * 1.06f),
            PropertyValuesHolder.ofFloat("scaleY", baseScale, baseScale * 1.06f)
        ).apply {
            duration = 3000
            repeatCount = ObjectAnimator.INFINITE
            repeatMode = ObjectAnimator.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        pulseAnimator?.cancel()
        if (isFinishing) service?.shutdownFromUserExit()
        if (serviceBound) {
            service?.onMessageReceived = null
            unbindService(serviceConnection)
            serviceBound = false
        }
    }
}
