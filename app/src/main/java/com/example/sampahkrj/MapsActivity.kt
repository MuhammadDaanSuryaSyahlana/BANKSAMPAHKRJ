package com.example.sampahkrj

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maps)

        // Ambil fragment map dari layout
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // 👉 Koordinat lokasi yang kamu mau (Rumah Daan / Sinduadi Sleman)
        val lokasiRumahDaan = LatLng(-7.755310, 110.361550)

        // Tambah marker di lokasi tersebut
        mMap.addMarker(
            MarkerOptions()
                .position(lokasiRumahDaan)
                .title("Rumah Daan")
        )

        // Langsung zoom ke lokasi
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(lokasiRumahDaan, 18f))

        // Optional: tombol zoom +/-
        mMap.uiSettings.isZoomControlsEnabled = true
    }
}
