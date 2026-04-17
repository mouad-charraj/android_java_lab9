package com.example.lab9.projetws;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.lab9.R;

import java.util.HashMap;
import java.util.Map;

public class AddEtudiant extends AppCompatActivity implements View.OnClickListener {

    private EditText nom_mouad, prenom_mouad;
    private Spinner ville_mouad;
    private RadioButton m_mouad, f_mouad;
    private Button add_mouad;
    private RequestQueue requestQueue_mouad;

    private static final String insertUrl_mouad = "http://10.0.2.2/lab/ws/createEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_etudiant);

        nom_mouad = findViewById(R.id.nom_mouad);
        prenom_mouad = findViewById(R.id.prenom_mouad);
        ville_mouad = findViewById(R.id.ville_mouad);
        m_mouad = findViewById(R.id.m_mouad);
        f_mouad = findViewById(R.id.f_mouad);
        add_mouad = findViewById(R.id.add_mouad);

        requestQueue_mouad = Volley.newRequestQueue(this);
        add_mouad.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == add_mouad) {
            String n = nom_mouad.getText().toString().trim();
            String p = prenom_mouad.getText().toString().trim();
            
            if (n.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Remplissez tout svp", Toast.LENGTH_SHORT).show();
                return;
            }

            save_mouad();
        }
    }

    private void save_mouad() {
        StringRequest request = new StringRequest(Request.Method.POST, insertUrl_mouad,
                response -> {
                    Toast.makeText(this, "Ok !", Toast.LENGTH_SHORT).show();
                    nom_mouad.setText("");
                    prenom_mouad.setText("");
                },
                error -> {
                    Log.e("DEBUG", "Erreur");
                }) {

            @Override
            protected Map<String, String> getParams() {
                String s = m_mouad.isChecked() ? "homme" : "femme";
                Map<String, String> params = new HashMap<>();
                params.put("nom", nom_mouad.getText().toString().trim());
                params.put("prenom", prenom_mouad.getText().toString().trim());
                params.put("ville", ville_mouad.getSelectedItem().toString());
                params.put("sexe", s);
                return params;
            }
        };
        requestQueue_mouad.add(request);
    }
}