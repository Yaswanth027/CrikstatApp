package com.example.crikstats

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.play.core.splitinstall.SplitInstallException
import com.google.android.play.core.splitinstall.SplitInstallManager
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus

class MainActivity : AppCompatActivity() {

    private lateinit var splitInstallManager: SplitInstallManager
    private lateinit var stateListener: SplitInstallStateUpdatedListener

    private val featureModuleName = "feature_player"
    private var currentSessionId = 0

    private lateinit var btnDownload: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        splitInstallManager = SplitInstallManagerFactory.create(this)

        btnDownload = findViewById(R.id.btn_download_module)
        progressBar = findViewById(R.id.progressBar)

        progressBar.visibility = View.GONE

        stateListener = SplitInstallStateUpdatedListener { state ->
            if (state.sessionId() == currentSessionId) {
                when (state.status()) {

                    SplitInstallSessionStatus.DOWNLOADING -> {
                        progressBar.visibility = View.VISIBLE
                    }

                    SplitInstallSessionStatus.INSTALLED -> {
                        progressBar.visibility = View.GONE
                        Toast.makeText(this, "Module installed", Toast.LENGTH_SHORT).show()
                        openPlayerStatsActivity()
                    }

                    SplitInstallSessionStatus.FAILED -> {
                        progressBar.visibility = View.GONE
                        btnDownload.isEnabled = true
                        Toast.makeText(
                            this,
                            "Install failed: ${state.errorCode()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }

        splitInstallManager.registerListener(stateListener)

        btnDownload.setOnClickListener {

            // If already installed → open it
            if (splitInstallManager.installedModules.contains(featureModuleName)) {
                openPlayerStatsActivity()
                return@setOnClickListener
            }

            btnDownload.isEnabled = false
            progressBar.visibility = View.VISIBLE

            val request = SplitInstallRequest.newBuilder()
                .addModule(featureModuleName)
                .build()

            splitInstallManager.startInstall(request)
                .addOnSuccessListener { sessionId ->
                    currentSessionId = sessionId
                }
                .addOnFailureListener { exception ->
                    progressBar.visibility = View.GONE
                    btnDownload.isEnabled = true

                    if (exception is SplitInstallException) {
                        Toast.makeText(
                            this,
                            "Install failed: ${exception.errorCode}",
                            Toast.LENGTH_LONG
                        ).show()
                    } else {
                        Toast.makeText(
                            this,
                            "Error: ${exception.localizedMessage}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }

    override fun onDestroy() {
        splitInstallManager.unregisterListener(stateListener)
        super.onDestroy()
    }

    private fun openPlayerStatsActivity() {
        val intent = Intent(this, Class.forName("com.example.featureplayer.PlayerStatsActivity"))
        startActivity(intent)
    }
}
