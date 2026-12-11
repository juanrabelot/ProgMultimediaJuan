package com.example.listajuanrabelo;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";
    private static final int REQUEST_LOCAL_NETWORK = 1001;

    private RecyclerView recyclerViewCoches;
    private ArrayList<Coche> listaCoches;
    private AdaptadorCoches adaptador;
    private RequestQueue cola;
    private CircularProgressIndicator progressBarCoches;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerViewCoches = findViewById(R.id.recyclerViewCoches);
        progressBarCoches = findViewById(R.id.progressBarCoches);
        listaCoches = new ArrayList<>();
        recyclerViewCoches.setLayoutManager(new LinearLayoutManager(this));

        DividerItemDecoration separador = new DividerItemDecoration(
                this,
                DividerItemDecoration.VERTICAL
        );
        recyclerViewCoches.addItemDecoration(separador);

        adaptador = new AdaptadorCoches(listaCoches);
        recyclerViewCoches.setAdapter(adaptador);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cola = Volley.newRequestQueue(this);
        comprobarPermisoYcargar();
    }

    private void comprobarPermisoYcargar() {
        if (android.os.Build.VERSION.SDK_INT >= 37
                && checkSelfPermission(Manifest.permission.ACCESS_LOCAL_NETWORK)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(
                    new String[]{Manifest.permission.ACCESS_LOCAL_NETWORK},
                    REQUEST_LOCAL_NETWORK
            );
        } else {
            cargarCoches();
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_LOCAL_NETWORK) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                cargarCoches();
            } else {
                Toast.makeText(
                        this,
                        "Se necesita permiso de red local para cargar la lista",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }

    private void cargarCoches() {
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET,
                URL_LISTAR,
                null,
                this::rellenarLista,
                error -> {
                    progressBarCoches.setVisibility(View.GONE);
                    Log.e(TAG, "Error al cargar los coches", error);
                    Toast.makeText(
                            this,
                            "No se ha podido conectar con el servidor. Comprueba que Apache está iniciado.",
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        progressBarCoches.setVisibility(View.VISIBLE);
        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        progressBarCoches.setVisibility(View.GONE);
        listaCoches.clear();

        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                listaCoches.add(new Coche(
                        objeto.getInt("id"),
                        objeto.getString("modelo"),
                        objeto.getString("marca"),
                        objeto.getString("imagen")
                ));
            }
        } catch (JSONException e) {
            Log.e(TAG, "Error al interpretar el JSON", e);
            Toast.makeText(
                    this,
                    "Los datos recibidos no son válidos",
                    Toast.LENGTH_LONG
            ).show();
        }

        adaptador.notifyDataSetChanged();
    }
}
