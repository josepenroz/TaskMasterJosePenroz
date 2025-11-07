package com.example.taskmaster;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;


public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    private final List<Tarea> listaTareas;

    public TareaAdapter(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }


    public static class TareaViewHolder extends RecyclerView.ViewHolder {
        public TextView descripcionTarea;
        public TextView prioridadTarea;
        public CheckBox checkBoxCompletada;

        public TareaViewHolder(View itemView) {
            super(itemView);

            descripcionTarea = itemView.findViewById(R.id.tv_descripcion_tarea);
            prioridadTarea = itemView.findViewById(R.id.tv_prioridad);
            checkBoxCompletada = itemView.findViewById(R.id.cb_tarea_completada);
        }
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tarea_card, parent, false);
        return new TareaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {

        Tarea tareaActual = listaTareas.get(position);

        holder.descripcionTarea.setText(tareaActual.getDescripcion());
        holder.prioridadTarea.setText("Prioridad: " + tareaActual.getPrioridad());
        holder.checkBoxCompletada.setChecked(tareaActual.isCompletada());
    }

    @Override
    public int getItemCount() {
        return listaTareas.size();
    }
}