package com.example.listajuanrabelo;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "com.example.listajuanrabelo.EXTRA_ID";
    private static final String TAG = "DetalleActivity";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    private MaterialToolbar toolbar;
    private TextView textViewModeloDetalle;
    private TextView textViewMarcaDetalle;
    private TextView textViewError;
    private ImageView imageViewCocheDetalle;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        toolbar = findViewById(R.id.toolbarDetalle);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detalle");
        }

        textViewModeloDetalle = findViewById(R.id.textViewModeloDetalle);
        textViewMarcaDetalle = findViewById(R.id.textViewMarcaDetalle);
        textViewError = findViewById(R.id.textViewError);
        imageViewCocheDetalle = findViewById(R.id.imageViewCocheDetalle);

        cola = Volley.newRequestQueue(this);
        cargarCoche();
    }

    private void cargarCoche() {
        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build()
                .toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                this::mostrarCoche,
                error -> {
                    if (error.networkResponse != null
                            && error.networkResponse.statusCode == 404) {
                        imageViewCocheDetalle.setVisibility(View.GONE);
                        textViewModeloDetalle.setVisibility(View.GONE);
                        textViewMarcaDetalle.setVisibility(View.GONE);
                        textViewError.setText("Este coche ya no existe.");
                        textViewError.setVisibility(View.VISIBLE);
                    } else {
                        Log.e(TAG, "No se pudo conectar con el servidor", error);
                        Toast.makeText(
                                this,
                                "No se ha podido conectar con el servidor",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );

        cola.add(peticion);
    }

    private void mostrarCoche(JSONObject objeto) {
        try {
            Coche coche = new Coche(
                    objeto.getInt("id"),
                    objeto.getString("modelo"),
                    objeto.getString("marca"),
                    objeto.getString("imagen")
            );

            toolbar.setTitle(coche.getModelo());
            textViewModeloDetalle.setText(coche.getModelo());
            textViewMarcaDetalle.setText(coche.getMarca());
            Glide.with(this)
                    .load(coche.getImagen())
                    .into(imageViewCocheDetalle);
        } catch (JSONException e) {
            Log.e(TAG, "Error al interpretar el JSON del detalle", e);
            Toast.makeText(
                    this,
                    "Los datos del coche no son válidos",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
