
package com.example.seminar04_1075;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button culegeBtn;
    private Button culegeAiBtn;
    private Button veziListaBtn;
    private Button galerieBtn;

    private ArrayList<Vagon> listaVagoane = new ArrayList<>();

    private VagonDatabase database;

    private final ActivityResultLauncher<Intent> addVagonLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            Vagon vagonPrimit =
                                    result.getData().getParcelableExtra(
                                            AddVagonActivity.EXTRA_VAGON_OBJECT
                                    );

                            if (vagonPrimit != null) {

                                salveazaVagonPrimit(vagonPrimit);
                            }
                        }
                    });

    private final ActivityResultLauncher<Intent> listaVagoaneLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK) {

                            incarcaVagoane();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        database = Room.databaseBuilder(
                this,
                VagonDatabase.class,
                "baza_date_vagoane"
        ).allowMainThreadQueries().build();

        culegeBtn = findViewById(R.id.culege_btn);
        culegeAiBtn = findViewById(R.id.culege_ai_btn);
        veziListaBtn = findViewById(R.id.vezi_lista_btn);
        galerieBtn = findViewById(R.id.galerie_btn);

        incarcaVagoane();

        galerieBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    GalerieVagoaneActivity.class
            );

            startActivity(intent);
        });

        culegeBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AddVagonActivity.class
            );

            addVagonLauncher.launch(intent);
        });

        culegeAiBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AddVagonAIActivity.class
            );

            addVagonLauncher.launch(intent);
        });

        veziListaBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ListaVagoaneActivity.class
            );

            listaVagoaneLauncher.launch(intent);
        });
    }

    private void salveazaVagonPrimit(Vagon vagon) {

        VagonDatabase.executor.execute(() -> {

            try {

                if (vagon.getId() == 0) {

                    long id = database.getVagonDAO().inserare(vagon);

                    vagon.setId((int) id);
                }

                List<Vagon> vagoaneDinBD =
                        database.getVagonDAO().selectareToate();

                runOnUiThread(() -> {

                    listaVagoane.clear();
                    listaVagoane.addAll(vagoaneDinBD);

                    Toast.makeText(
                            this,
                            "Vagon adaugat! Total: " + listaVagoane.size(),
                            Toast.LENGTH_LONG
                    ).show();
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    Toast.makeText(
                            this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void incarcaVagoane() {

        VagonDatabase.executor.execute(() -> {

            try {

                List<Vagon> vagoaneDinBD =
                        database.getVagonDAO().selectareToate();

                runOnUiThread(() -> {

                    listaVagoane.clear();
                    listaVagoane.addAll(vagoaneDinBD);
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    Toast.makeText(
                            this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }
}
