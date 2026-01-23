package com.ezpass.expressway.base

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Build
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.io.Serializable

open class BaseActivity : AppCompatActivity() {

    protected val activityLauncher: BetterActivityResult<Intent, ActivityResult> = BetterActivityResult.registerActivityForResult(this)

    private lateinit var mNetworkReceiver: BroadcastReceiver
    private var isReceiverRegistered = false
    private var isConnected = false
    private var wasConnected = true


    companion object {
        val mActivity = mutableListOf<BaseActivity>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val activityName = this::class.java.simpleName
        println("Current Activity: $activityName")

        getActiveActivities()

        // check internet status
        mNetworkReceiver = NetworkChangeReceiver()
        if (!isReceiverRegistered) {
            registerNetworkBroadcast()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isReceiverRegistered) {
            unregisterNetworkChanges()
        }
    }

    override fun onStop() {
        super.onStop()
        mActivity.remove(this)
        if (isReceiverRegistered) {
            unregisterNetworkChanges()
        }
    }

    override fun onResume() {
        super.onResume()
        if (!isReceiverRegistered) {
            registerNetworkBroadcast()
        }
    }

    fun <T : Serializable?> getSerializable(
        intent: Intent,
        key: String,
        m_class: Class<T>,
    ): T {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(
                key,
                m_class,
            )!!
        } else {
            intent.getSerializableExtra(key) as T
        }
    }

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        val view = currentFocus
        val ret = super.dispatchTouchEvent(event)
        if (view is EditText) {
            val w = currentFocus
            if (w != null) {
                val scrcoords = IntArray(2)
                w.getLocationOnScreen(scrcoords)
                val x = event.rawX + w.left - scrcoords[0]
                val y = event.rawY + w.top - scrcoords[1]
                if (event.action == MotionEvent.ACTION_UP && (x < w.left || x >= w.right || y < w.top || y > w.bottom)) {
                    val imm = getSystemService(INPUT_METHOD_SERVICE) as? InputMethodManager
                    imm?.hideSoftInputFromWindow(window.currentFocus?.windowToken, 0)
                }
            }
        }
        return ret
    }

    private fun registerNetworkBroadcast() {
        registerReceiver(
            mNetworkReceiver,
            IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION),
        )
        isReceiverRegistered = true
    }

    private fun unregisterNetworkChanges() {
        try {
            unregisterReceiver(mNetworkReceiver)
            isReceiverRegistered = false
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
        }
    }
    fun showNoInternetDialog(isConnected: Boolean) {
        this.isConnected = isConnected
        if (!isConnected) {
            Toast.makeText(this, "No Internet", Toast.LENGTH_SHORT).show()
        } else {
            if (!wasConnected) {
                refreshActivity()
            }
        }
        wasConnected = isConnected
    }

    private fun refreshActivity() {
        recreate()
    }

    open fun gotoActivityForResult(activity: Activity, intent: Intent, activityResult: BetterActivityResult.OnActivityResult<ActivityResult>){
        if(activity is BaseActivity) {
            activity.activityLauncher.launch(intent, activityResult)
        }
    }

    override fun onStart() {
        super.onStart()
        mActivity.add(this)
    }

    private fun getActiveActivities(): List<BaseActivity> {
        return mActivity
    }

    open fun statusBarColor(color : Int) {
        window.statusBarColor = ContextCompat.getColor(this, color)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

}

