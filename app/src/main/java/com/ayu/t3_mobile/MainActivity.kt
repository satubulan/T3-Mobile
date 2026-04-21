package com.ayu.t3_mobile

import android.os.Bundle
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

        // Setup Window Insets (Bawaan dari kodemu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi Widget
        val etNama = findViewById<EditText>(R.id.et_nama)
        val rgKelamin = findViewById<RadioGroup>(R.id.rg_kelamin)
        val cbMembaca = findViewById<CheckBox>(R.id.cb_membaca)
        val cbCoding = findViewById<CheckBox>(R.id.cb_coding)
        val cbOlahraga = findViewById<CheckBox>(R.id.cb_olahraga)
        val btnTampilkan = findViewById<Button>(R.id.btn_tampilkan)
        val tvHasil = findViewById<TextView>(R.id.tv_hasil)

        // 2. Logika ketika tombol "Tampilkan" diklik
        btnTampilkan.setOnClickListener {
            val nama = etNama.text.toString().trim()

            // --- Validasi 1: Nama tidak boleh kosong ---
            if (nama.isEmpty()) {
                etNama.error = "Nama tidak boleh kosong"
                Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Menghentikan eksekusi jika validasi gagal
            }

            // --- Validasi 2: Jenis kelamin harus dipilih ---
            val selectedGenderId = rgKelamin.checkedRadioButtonId
            if (selectedGenderId == -1) {
                Toast.makeText(this, "Silakan pilih jenis kelamin terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Mengambil teks dari RadioButton yang terpilih
            val rbTerpilih = findViewById<RadioButton>(selectedGenderId)
            val kelamin = rbTerpilih.text.toString()

            // --- Mengumpulkan Data Hobi (Checkbox) ---
            val hobiList = mutableListOf<String>()
            if (cbMembaca.isChecked) hobiList.add("Membaca")
            if (cbCoding.isChecked) hobiList.add("Coding")
            if (cbOlahraga.isChecked) hobiList.add("Olahraga")

            // Format jika hobi ada yang dipilih atau tidak
            val hobiText = if (hobiList.isNotEmpty()) {
                hobiList.joinToString(", ")
            } else {
                "Tidak ada hobi yang dipilih"
            }

            // --- Menampilkan hasil ke TextView ---
            val hasilOutput = """
                Nama        : $nama
                Kelamin     : $kelamin
                Hobi        : $hobiText
            """.trimIndent()

            // Ubah gaya teks kembali normal (menghilangkan italic default)
            tvHasil.setTypeface(null, android.graphics.Typeface.NORMAL)
            tvHasil.setTextColor(android.graphics.Color.BLACK)
            tvHasil.text = hasilOutput
        }
    }
}