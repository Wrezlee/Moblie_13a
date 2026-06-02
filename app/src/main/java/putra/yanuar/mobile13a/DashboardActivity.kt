package putra.yanuar.mobile13a

import android.app.Dialog
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import putra.yanuar.mobile13a.databinding.ActivityDashboardBinding
import putra.yanuar.mobile13a.databinding.DialogSettingBinding

class DashboardActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var b: ActivityDashboardBinding
    private lateinit var bDialog: DialogSettingBinding
    private lateinit var dialog: Dialog
    private lateinit var adapter: ArrayAdapter<String>

    private val arrWarna = arrayOf(
        "Abu-abu",
        "Biru",
        "Cyan",
        "Hijau",
        "Hitam",
        "Kuning",
        "Merah",
        "Putih",
        "Ungu"
    )

    private fun readFromSharedPreference() {
        val sharedPref = getSharedPreferences("MySharedPref", MODE_PRIVATE)

        b.btnTombol.text = sharedPref.getString("button", "Tombol")
        b.txtNama.text = sharedPref.getString("textview", "Halo Dunia")
        b.txtNama.textSize = sharedPref.getFloat("fontsize", 16f)
        b.dashboard.setBackgroundColor(getInt("background"))
    }

    private fun writeToSharedPreference() {
        val sharedPref = getSharedPreferences("MySharedPref", MODE_PRIVATE)

        with(sharedPref.edit()) {
            putString("button", bDialog.edBtnText.text.toString())
            putString("textview", bDialog.edText.text.toString())
            putFloat("fontsize", bDialog.edUkuranFont.text.toString().toFloat())

            val posisi = bDialog.spinner.selectedItemPosition

            when (arrWarna[posisi]) {
                "Abu-abu" -> putInt("background", Color.LTGRAY)
                "Biru" -> putInt("background", Color.BLUE)
                "Cyan" -> putInt("background", Color.CYAN)
                "Hijau" -> putInt("background", Color.GREEN)
                "Hitam" -> putInt("background", Color.BLACK)
                "Kuning" -> putInt("background", Color.YELLOW)
                "Merah" -> putInt("background", Color.RED)
                "Putih" -> putInt("background", Color.WHITE)
                "Ungu" -> putInt("background", Color.MAGENTA)
            }

            apply()
        }
    }

    private fun SharedPreferences.getInt(key: String): Int {
        return this.getInt(key, Color.WHITE)
    }

    private fun getInt(key: String): Int {
        val sharedPref = getSharedPreferences("MySharedPref", MODE_PRIVATE)
        return sharedPref.getInt(key, Color.WHITE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(b.root)

        readFromSharedPreference()

        dialog = Dialog(this)
        bDialog = DialogSettingBinding.inflate(layoutInflater)
        dialog.setContentView(bDialog.root)

        dialog.window?.setLayout(
            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )

        dialog.setCancelable(false)

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            arrWarna
        )

        bDialog.spinner.adapter = adapter

        bDialog.btnBatal.setOnClickListener(this)
        bDialog.btnSimpan.setOnClickListener(this)
    }

    override fun onStart() {
        super.onStart()
        readFromSharedPreference()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_options, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        dialog.window?.setLayout(
            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )

        dialog.show()

        return super.onOptionsItemSelected(item)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            bDialog.btnBatal.id -> {
                dialog.dismiss()
            }

            bDialog.btnSimpan.id -> {
                writeToSharedPreference()
                readFromSharedPreference()
                dialog.dismiss()
            }
        }
    }
}