package com.example.taskmaster;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.RadioButton;
import java.util.ArrayList;
import java.util.List;

public class ActivityTareas extends AppCompatActivity {


    private Spinner spinnerPrioridad;
    private CheckBox checkBoxFinalizada;
    private ProgressBar progressBar;
    private RatingBar ratingBar;
    private RadioGroup radioGroupTipo;
    private Button btnGuardarTarea;


    private RecyclerView recyclerViewTareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tareas);


        spinnerPrioridad = findViewById(R.id.spinner_prioridad);
        checkBoxFinalizada = findViewById(R.id.checkbox_finalizada);
        progressBar = findViewById(R.id.progress_completado);
        ratingBar = findViewById(R.id.rating_productividad);
        radioGroupTipo = findViewById(R.id.radio_group_tipo);
        btnGuardarTarea = findViewById(R.id.btn_guardar_tarea);


        recyclerViewTareas = findViewById(R.id.recyclerview_tareas);


        progressBar.setMax(100);
        progressBar.setProgress(30);


        btnGuardarTarea.setOnClickListener(v -> {

            String prioridad = spinnerPrioridad.getSelectedItem().toString();


            boolean finalizada = checkBoxFinalizada.isChecked();


            float rating = ratingBar.getRating();


            int selectedId = radioGroupTipo.getCheckedRadioButtonId();
            String tipoTarea = "No Seleccionado";
            if (selectedId != -1) {
                RadioButton selectedRadioButton = findViewById(selectedId);
                tipoTarea = selectedRadioButton.getText().toString();
            }


            String mensaje = "Tarea Guardada:" +
                    "\nPrioridad: " + prioridad +
                    "\nFinalizada: " + (finalizada ? "Sí" : "No") +
                    "\nTipo: " + tipoTarea +
                    "\nCalificación: " + rating + " estrellas";

            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();


        });


        recyclerViewTareas.setLayoutManager(new LinearLayoutManager(this));


        List<Tarea> tareasDeEjemplo = new ArrayList<>();
        tareasDeEjemplo.add(new Tarea("Terminar el proyecto TaskMaster", "Alta", false));
        tareasDeEjemplo.add(new Tarea("Implementar RecyclerView y CardView", "Media", true));
        tareasDeEjemplo.add(new Tarea("Corregir errores de paquete", "Alta", true));
        tareasDeEjemplo.add(new Tarea("Comprar víveres", "Baja", false));


        TareaAdapter adapter = new TareaAdapter(tareasDeEjemplo);
        recyclerViewTareas.setAdapter(adapter);
    }
}