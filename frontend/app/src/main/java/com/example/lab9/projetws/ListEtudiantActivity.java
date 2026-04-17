package com.example.lab9.projetws;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.lab9.R;
import com.example.lab9.adapter.EtudiantAdapter;
import com.example.lab9.beans.Etudiant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListEtudiantActivity extends AppCompatActivity {

    private RecyclerView recyclerView_mouad;
    private EtudiantAdapter adapter_mouad;
    private List<Etudiant> etudiantList_mouad = new ArrayList<>();
    private RequestQueue requestQueue_mouad;

    // Connexion backend
    private static final String loadUrl_mouad = "http://10.0.2.2/lab/ws/loadEtudiant.php";
    private static final String deleteUrl_mouad = "http://10.0.2.2/lab/ws/deleteEtudiant.php";
    private static final String updateUrl_mouad = "http://10.0.2.2/lab/ws/updateEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_etudiant);

        recyclerView_mouad = findViewById(R.id.recyclerView_mouad);
        recyclerView_mouad.setLayoutManager(new LinearLayoutManager(this));

        requestQueue_mouad = Volley.newRequestQueue(this);

        chargerDonnees_mouad();
    }

    // Récupérer les étudiants
    private void chargerDonnees_mouad() {
        StringRequest request = new StringRequest(Request.Method.POST, loadUrl_mouad,
                response -> {
                    try {
                        Type type = new TypeToken<List<Etudiant>>(){}.getType();
                        List<Etudiant> result = new Gson().fromJson(response, type);
                        
                        etudiantList_mouad.clear();
                        if (result != null) {
                            etudiantList_mouad.addAll(result);
                        }
                        
                        adapter_mouad = new EtudiantAdapter(etudiantList_mouad, etudiant -> {
                            menuActions_mouad(etudiant);
                        });
                        recyclerView_mouad.setAdapter(adapter_mouad);
                    } catch (Exception e) {
                        Log.e("DEBUG_MOUAD", "Erreur JSON");
                    }
                },
                error -> Log.e("DEBUG_MOUAD", "Erreur serveur"));
        requestQueue_mouad.add(request);
    }

    // Menu modifier / supprimer
    private void menuActions_mouad(Etudiant etudiant) {
        String[] choix = {"Modifier", "Supprimer"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Etudiant : " + etudiant.getNom());
        builder.setItems(choix, (dialog, which) -> {
            if (choix[which].equals("Modifier")) {
                fenetreModif_mouad(etudiant);
            } else {
                alerteSuppr_mouad(etudiant);
            }
        });
        builder.show();
    }

    private void alerteSuppr_mouad(Etudiant etudiant) {
        new AlertDialog.Builder(this)
                .setTitle("Attention")
                .setMessage("Supprimer " + etudiant.getNom() + " ?")
                .setPositiveButton("Oui", (dialog, which) -> delete_mouad(etudiant.getId()))
                .setNegativeButton("Non", null)
                .show();
    }

    private void delete_mouad(int id) {
        StringRequest request = new StringRequest(Request.Method.POST, deleteUrl_mouad,
                response -> {
                    Toast.makeText(this, "Supprimé !", Toast.LENGTH_SHORT).show();
                    chargerDonnees_mouad();
                },
                error -> Log.e("DEBUG_MOUAD", "Erreur")) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                return params;
            }
        };
        requestQueue_mouad.add(request);
    }

    private void fenetreModif_mouad(Etudiant etudiant) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View v = LayoutInflater.from(this).inflate(R.layout.activity_add_etudiant, null);
        builder.setView(v);

        EditText n = v.findViewById(R.id.nom_mouad);
        EditText p = v.findViewById(R.id.prenom_mouad);
        Spinner vi = v.findViewById(R.id.ville_mouad);
        RadioButton m = v.findViewById(R.id.m_mouad);
        RadioButton f = v.findViewById(R.id.f_mouad);
        v.findViewById(R.id.add_mouad).setVisibility(View.GONE);
        v.findViewById(R.id.signature_mouad_view).setVisibility(View.GONE);

        n.setText(etudiant.getNom());
        p.setText(etudiant.getPrenom());
        if ("homme".equalsIgnoreCase(etudiant.getSexe())) m.setChecked(true); else f.setChecked(true);

        builder.setPositiveButton("Sauvegarder", (dialog, which) -> {
            update_mouad(etudiant.getId(), n.getText().toString(), p.getText().toString(),
                    vi.getSelectedItem().toString(), m.isChecked() ? "homme" : "femme");
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void update_mouad(int id, String n, String p, String v, String s) {
        StringRequest request = new StringRequest(Request.Method.POST, updateUrl_mouad,
                response -> {
                    Toast.makeText(this, "Mis à jour !", Toast.LENGTH_SHORT).show();
                    chargerDonnees_mouad();
                },
                error -> Log.e("DEBUG_MOUAD", "Erreur")) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                params.put("nom", n);
                params.put("prenom", p);
                params.put("ville", v);
                params.put("sexe", s);
                return params;
            }
        };
        requestQueue_mouad.add(request);
    }
}