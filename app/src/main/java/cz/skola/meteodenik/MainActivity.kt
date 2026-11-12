package cz.skola.meteodenik

import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.content.ContextCompat
import cz.skola.meteodenik.ui.MestaObrazovka
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme

private const val TAG = "Cyklus"
private val receiver = ZaznamUlozenReceiver { mesto ->
    Log.d(TAG, "MainActivity dostala zprávu o uložení: $mesto")
}

class MainActivity : ComponentActivity() {
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "MainActivity  onStart")
        ContextCompat.registerReceiver(
            this,
            receiver,
            IntentFilter(ZaznamUlozenReceiver.ACTION_ZAZNAM_ULOZEN),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MainActivity  onDestroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "MainActivity  onRestart")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "MainActivity  onStop")
        unregisterReceiver(receiver)
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "MainActivity  onPause")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "MainActivity  onResume")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "MainActivity  onCreate   (savedInstanceState = $savedInstanceState)")
        enableEdgeToEdge()
        setContent {
            MeteoDenikTheme {
                enableEdgeToEdge()
                setContent {
                    MeteoDenikTheme {
                        MestaObrazovka()
                    }
                }
            }
        }
    }
}