package com.example.menghitungnilaimahasiswa;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class KonversiNilai extends AppCompatActivity {
EditText edNama,edTugas,edKehadiran,edUTS,edUAS,edNilaiAkhir,edHuruf;
Button btnHitung;
String vHuruf;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konversi_nilai);
        edNama = findViewById(R.id.edNama);
        edTugas = findViewById(R.id.edTugas);
        edKehadiran = findViewById(R.id.edKehadiran);
        edUTS = findViewById(R.id.edUTS);
        edUAS = findViewById(R.id.edUAS);
        edNilaiAkhir = findViewById(R.id.edNilaiAkhir);
        edHuruf = findViewById(R.id.edHuruf);
        btnHitung = findViewById(R.id.btnHitung);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float tugas = Float.parseFloat(edTugas.getText().toString());
                float kehadiran = Float.parseFloat(edKehadiran.getText().toString());
                double nilai_akhir = (0.4 * tugas) + (0.6 * kehadiran);

                if(nilai_akhir >= 80){
                    vHuruf = "A";
                }else if(nilai_akhir >= 70){
                    vHuruf = "B";
                }else{
                    vHuruf = "C";
                }

                edNilaiAkhir.setText(""+ nilai_akhir);
                edHuruf.setText(vHuruf);
            }
        });
    }
}