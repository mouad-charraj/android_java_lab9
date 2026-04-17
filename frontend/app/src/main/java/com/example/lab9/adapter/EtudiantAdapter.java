package com.example.lab9.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab9.R;
import com.example.lab9.beans.Etudiant;

import java.util.List;

/**
 * Adapter personnalisé avec le style de Mouad
 */
public class EtudiantAdapter extends RecyclerView.Adapter<EtudiantAdapter.EtudiantViewHolder_mouad> {

    private List<Etudiant> etudiants_mouad;
    private OnItemClickListener_mouad listener_mouad;

    // Interface de clic unique
    public interface OnItemClickListener_mouad {
        void onItemClick(Etudiant etudiant);
    }

    public EtudiantAdapter(List<Etudiant> etudiants, OnItemClickListener_mouad listener) {
        this.etudiants_mouad = etudiants;
        this.listener_mouad = listener;
    }

    @NonNull
    @Override
    public EtudiantViewHolder_mouad onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // On utilise le layout item_etudiant personnalisé
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_etudiant, parent, false);
        return new EtudiantViewHolder_mouad(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EtudiantViewHolder_mouad holder, int position) {
        Etudiant e = etudiants_mouad.get(position);
        
        // Affichage stylé par Mouad
        holder.txtNomPrenom_mouad.setText(e.getNom() + " " + e.getPrenom());
        holder.txtVilleSexe_mouad.setText(e.getVille() + " | " + e.getSexe());
        
        // Gestion du clic sur l'élément
        holder.itemView.setOnClickListener(v -> {
            if (listener_mouad != null) {
                listener_mouad.onItemClick(e);
            }
        });
    }

    @Override
    public int getItemCount() {
        return etudiants_mouad.size();
    }

    // ViewHolder avec variables _mouad
    public static class EtudiantViewHolder_mouad extends RecyclerView.ViewHolder {
        TextView txtNomPrenom_mouad, txtVilleSexe_mouad;

        public EtudiantViewHolder_mouad(@NonNull View itemView) {
            super(itemView);
            txtNomPrenom_mouad = itemView.findViewById(R.id.txtNomPrenom_mouad);
            txtVilleSexe_mouad = itemView.findViewById(R.id.txtVilleSexe_mouad);
        }
    }
}