
package com.example.seminar04_1075;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.EditText;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class ListaVagoaneActivity extends AppCompatActivity {

    private ListView listaVagoaneLv;
    private ArrayList<Vagon> listaVagoane;
    private VagonAdapter adapter;

    private EditText cautaVagonEt;
    private Button cautaVagonBtn;

    private VagonDatabase database;

    private final ActivityResultLauncher<Intent> editVagonLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK) {

                            incarcaVagoane();

                            Toast.makeText(this,
                                    "Vagon modificat cu succes!",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_vagoane);

        database = Room.databaseBuilder(
                this,
                VagonDatabase.class,
                "baza_date_vagoane"
        ).allowMainThreadQueries().build();

        listaVagoaneLv = findViewById(R.id.listview);
        cautaVagonEt = findViewById(R.id.cautaVagon_et);
        cautaVagonBtn = findViewById(R.id.cautaVagon_btn);

        listaVagoane = new ArrayList<>();

        adapter = new VagonAdapter(
                listaVagoane,
                this,
                R.layout.item_vagon
        );

        listaVagoaneLv.setAdapter(adapter);

        incarcaVagoane();

        // Cautare dupa tip
        cautaVagonBtn.setOnClickListener(v -> cautaVagon());

        // Modificare la click
        listaVagoaneLv.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Vagon vagonSelectat =
                            listaVagoane.get(position);

                    Intent intent = new Intent(
                            this,
                            AddVagonActivity.class
                    );

                    intent.putExtra(
                            AddVagonActivity.EXTRA_VAGON_OBJECT,
                            vagonSelectat
                    );

                    editVagonLauncher.launch(intent);
                }
        );

        // Stergere la long click
        listaVagoaneLv.setOnItemLongClickListener(
                (parent, view, position, id) -> {

                    Vagon vagonSelectat =
                            listaVagoane.get(position);

                    stergeVagon(vagonSelectat);

                    return true;
                }
        );
    }

    // Selectarea tuturor vagoanelor
    private void incarcaVagoane() {

        listaVagoaneLv.setEnabled(false);

        VagonDatabase.executor.execute(() -> {

            try {

                List<Vagon> vagoaneDinBD =
                        database.getVagonDAO().selectareToate();

                runOnUiThread(() -> {

                    listaVagoane.clear();
                    listaVagoane.addAll(vagoaneDinBD);

                    adapter.notifyDataSetChanged();

                    trimiteListaActualizata();

                    listaVagoaneLv.setEnabled(true);
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    listaVagoaneLv.setEnabled(true);

                    Toast.makeText(this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    // Selectarea dupa criteriu
    private void cautaVagon() {

        String tip = cautaVagonEt.getText().toString().trim();

        if (tip.isEmpty()) {
            cautaVagonEt.setError("Introduceti tipul vagonului!");
            return;
        }

        VagonDatabase.executor.execute(() -> {

            try {

                Vagon vagon =
                        database.getVagonDAO().selectareDupaTip(tip);

                runOnUiThread(() -> {

                    if (vagon != null) {

                        Toast.makeText(this,
                                vagon.toString(),
                                Toast.LENGTH_LONG).show();

                    } else {

                        Toast.makeText(this,
                                "Vagonul nu a fost gasit!",
                                Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    Toast.makeText(this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    // Stergerea unui vagon
    private void stergeVagon(Vagon vagon) {

        listaVagoaneLv.setEnabled(false);

        VagonDatabase.executor.execute(() -> {

            try {

                database.getVagonDAO().stergere(vagon);

                runOnUiThread(() -> {

                    Toast.makeText(this,
                            "Vagon sters!",
                            Toast.LENGTH_SHORT).show();

                    incarcaVagoane();
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    listaVagoaneLv.setEnabled(true);

                    Toast.makeText(this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private void trimiteListaActualizata() {

        Intent intentRezultat = new Intent();

        intentRezultat.putParcelableArrayListExtra(
                "lista_vagoane",
                listaVagoane
        );

        setResult(RESULT_OK, intentRezultat);
    }
}
