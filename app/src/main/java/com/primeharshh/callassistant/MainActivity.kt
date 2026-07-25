package com.primeharshh.callassistant

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 100, 40, 40)

        val info = TextView(this)
        info.text = "Call Assistant Setup\n\n" +
                "Step 1: Grant permissions\n" +
                "Step 2: Set this app as default Caller ID / Call Screening app"
        layout.addView(info)

        val permBtn = Button(this)
        permBtn.text = "Grant Permissions"
        permBtn.setOnClickListener {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    android.Manifest.permission.READ_PHONE_STATE,
                    android.Manifest.permission.READ_CALL_LOG,
                    android.Manifest.permission.RECORD_AUDIO,
                    android.Manifest.permission.ANSWER_PHONE_CALLS,
                    android.Manifest.permission.POST_NOTIFICATIONS,
                    android.Manifest.permission.SEND_SMS
                ),
                101
            )
        }
        layout.addView(permBtn)

        val setDefaultBtn = Button(this)
        setDefaultBtn.text = "Set as Default Screening App"
        setDefaultBtn.setOnClickListener {
            val roleIntent = Intent(android.app.role.RoleManager.ACTION_REQUEST_ROLE)
            roleIntent.putExtra(
                android.app.role.RoleManager.EXTRA_ROLE_NAME,
                android.app.role.RoleManager.ROLE_CALL_SCREENING
            )
            startActivity(roleIntent)
        }
        layout.addView(setDefaultBtn)

        setContentView(layout)
    }
}
