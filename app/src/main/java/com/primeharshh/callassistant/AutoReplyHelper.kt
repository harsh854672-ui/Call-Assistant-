package com.primeharshh.callassistant

import android.content.Context
import android.telephony.SmsManager
import android.util.Log

object AutoReplyHelper {

    private const val REPLY_MESSAGE =
        "Hi, Harshit abhi call receive nahi kar paaya. Thodi der mein call back karunga. " +
        "Zaroori ho to yahin WhatsApp/message kar dein."

    fun sendMissedCallReply(context: Context, number: String) {
        try {
            val smsManager = context.getSystemService(SmsManager::class.java)
            smsManager.sendTextMessage(number, null, REPLY_MESSAGE, null, null)
            Log.d("AutoReplyHelper", "Auto-reply sent to $number")
        } catch (e: Exception) {
            Log.e("AutoReplyHelper", "Failed to send SMS: ${e.message}")
        }
    }
}
