package com.example.t3_mobile

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val btnTampilkan = findViewById<Button>(R.id.btnTampilkan)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)
        val tvErrorGender = findViewById<TextView>(R.id.tvErrorGender)

        btnTampilkan.setOnClickListener {

            val namaInput = etName.text.toString()

            if (namaInput.isEmpty()) {
                etName.error = "Nama tidak boleh kosong"
                return@setOnClickListener
            }

            val selectedId = rgGender.checkedRadioButtonId
            if (selectedId == -1) {
                tvErrorGender.visibility = View.VISIBLE
                tvErrorGender.text = "Pilih jenis kelamin"
                return@setOnClickListener
            } else {
                tvErrorGender.visibility = View.GONE
            }

            val gender = findViewById<RadioButton>(selectedId).text.toString()

            // HOBI (pakai list + koma)
            val listHobi = mutableListOf<String>()

            if (cbMembaca.isChecked) listHobi.add("Membaca")
            if (cbCoding.isChecked) listHobi.add("Coding")
            if (cbOlahraga.isChecked) listHobi.add("Olahraga")

            val hobi = if (listHobi.isEmpty()) {
                "Tidak ada"
            } else {
                listHobi.joinToString(", ")
            }

            // OUTPUT
            val hasil = """
                Nama: $namaInput
                Jenis Kelamin: $gender
                Hobi: $hobi
            """.trimIndent()

            tvHasil.text = hasil

            // WARNA BIRU
            tvHasil.setTextColor(Color.parseColor("#5C6BC0"))
        }
    }
}