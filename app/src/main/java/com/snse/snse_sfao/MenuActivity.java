package com.snse.snse_sfao;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.snse.snse_sfao.Data.CdeLine;
import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.Dossier;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    TextView  tvTitle, tvTitle2;
    LinearLayout EntreeId, PrepaId, ScanId, FabId, VidId;

    public static ArrayList<Dossier> Dossiers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        DbTools.ReadServer_Dossiers(Dossiers, Global.cdeLine.CdeLigne_ProduitID);
        for (Dossier dossier : Dossiers) {
            Global.dossier = dossier;
        }
        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom );
        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant );
        EntreeId = findViewById(R.id.EntreeId);
        EntreeId.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                        Intent intent = new Intent(getApplicationContext(), EntreeActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                return false;
            }
        });

        PrepaId = findViewById(R.id.PrepaId);
        PrepaId.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                Intent intent = new Intent(getApplicationContext(), PrepaActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return false;
            }
        });


        ScanId = findViewById(R.id.ScanId);
        ScanId.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                Intent intent = new Intent(getApplicationContext(), ScanActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return false;
            }
        });


        FabId = findViewById(R.id.FabId);
        FabId.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                Intent intent = new Intent(getApplicationContext(), FabGammeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return false;
            }
        });

        VidId = findViewById(R.id.VidId);
        VidId.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                Intent intent = new Intent(getApplicationContext(), VidMacActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return false;
            }
        });







    }

    @Override
    public void onResume() {
        super.onResume();



    }


}
