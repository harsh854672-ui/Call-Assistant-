package com.primeharshh.callassistant

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log

class CallReceiver : BroadcastReceiver() {

    companion object {
        private var wasRinging = false
        private var incomingNumber: String? = null
    }

    override fun onReceive(context: Context, intent: Intent) {
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
        val number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                wasRinging = true
                incomingNumber = number
                Log.d("CallReceiver", "Ringing: $number")
            }

            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                wasRinging = false
            }

            TelephonyManager.EXTRA_STATE_IDLE -> {
                if (wasRinging) {
                    Log.d("CallReceiver", "Missed call from: $incomingNumber")
                    incomingNumber?.let {
                        AutoReplyHelper.sendMissedCallReply(context, it)
                    }
                }
                wasRinging = false
            }
        }
    }
}
