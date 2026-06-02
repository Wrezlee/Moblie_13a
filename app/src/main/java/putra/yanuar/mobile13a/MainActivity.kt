package putra.yanuar.mobile13a

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import putra.yanuar.mobile13a.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var b: ActivityMainBinding
    private lateinit var sharedPref: SharedPreferences

    // Ganti IP ini sesuai alamat server kamu
    private val urlApi = "http://10.114.14.139/kampus/login.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        sharedPref = getSharedPreferences("MySharedPref", MODE_PRIVATE)

        readFromSharedPreference()

        b.btnLogin.setOnClickListener(this)
    }

    override fun onStart() {
        super.onStart()
        readFromSharedPreference()
    }

    private fun writeSharedPreference() {
        val editor = sharedPref.edit()
        editor.putString("username", b.edUsername.text.toString())
        editor.putString("password", b.edPassword.text.toString())
        editor.apply()
    }

    private fun readFromSharedPreference() {
        val username = sharedPref.getString("username", "")
        val password = sharedPref.getString("password", "")

        if (!username.isNullOrEmpty() && !password.isNullOrEmpty()) {
            b.edUsername.setText(username)
            b.edPassword.setText(password)

            login(username, password)
        }
    }

    private fun login(username: String, password: String) {
        val request = object : StringRequest(
            Method.POST,
            urlApi,
            Response.Listener { response ->
                try {
                    val sukses = JSONObject(response).getString("sukses")

                    if (sukses.equals("111", ignoreCase = true)) {
                        writeSharedPreference()

                        val intent = Intent(this, DashboardActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Username / password salah",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Format response API salah",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            Response.ErrorListener {
                Toast.makeText(
                    this,
                    "Login gagal, cek koneksi jaringan anda",
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val hm = HashMap<String, String>()
                hm["username"] = username
                hm["password"] = password
                return hm
            }
        }

        request.retryPolicy = DefaultRetryPolicy(
            5000,
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        val queue = Volley.newRequestQueue(this)
        queue.add(request)
    }

    override fun onClick(v: View?) {
        if (v?.id == b.btnLogin.id) {
            login(
                b.edUsername.text.toString(),
                b.edPassword.text.toString()
            )
        }
    }
}