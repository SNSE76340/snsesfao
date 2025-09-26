package com.snse.snse_sfao;

import android.content.Intent;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.Fab;
import com.snse.snse_sfao.Data.FabResult;
import com.snse.snse_sfao.Data.FabResultResCount;
import com.snse.snse_sfao.Data.dProcess;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

public class FabGammeActivity extends AppCompatActivity {

    TextView tvTitle, tvTitle2, tvTotCard;
    ListView lfEntree, lfEnt;

    ArrayList<dProcess> Processs = new ArrayList<>();
    ArrayList<FabResultResCount> fabResultRessCounts = new ArrayList<>();
    ArrayList<HashMap<String, String>> lf2lEnt = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter saEnt;

    ArrayList<Fab> Fabs = new ArrayList<>();

    ArrayList<HashMap<String, String>> lf2l = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter sa;

    boolean OnLoadCdeHeader = false;

    int Carte_A_Fab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fabgamme);
        final ToneGenerator toneGen1 = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant);

        tvTotCard = findViewById(R.id.tvTotCard);
        Carte_A_Fab = Global.dossier.Dossier_Qte;
        tvTotCard.setText("Nb Cartes à Fab: " + Carte_A_Fab + " ");

        HashMap<String, String> item;
        item = new HashMap<String, String>();
        item.put("col1", "ID");
        item.put("col2", "Process");
        item.put("col3", "OK");
        item.put("col4", "NOK");
        item.put("col5", "NT");
        lf2lEnt.add(item);

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent5cols,
                new String[]{"col1", "col2", "col3", "col4", "col5"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE});

        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);
        lfEnt.setFocusable(false);

        lfEntree = (ListView) findViewById(R.id.lfEntree);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det5cols,
                new String[]{"col1", "col2", "col3", "col4", "col5"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE});
        lfEntree.setAdapter(sa);

        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id)
            {
                int iProc = position;
                System.out.println("FabGammeDetActivity" );
                Global.dprocess = Processs.get(iProc);
                Global.CardID = "";
                Intent intent = new Intent(getApplicationContext(), FabGammeDetActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);

            }


        });
        lfEntree.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adpterView, View view, int position, long id) {
                int iProc = position;
                System.out.println("onItemClick FabGammeCardsActivity" );
                Global.dprocess = Processs.get(iProc);
                Intent intent = new Intent(getApplicationContext(), FabGammeCardsActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);

                return true;
            }
        });

    }

    @Override
    public void onResume() {
        super.onResume();

        try {

            DbTools.ReadServer_Fab(Fabs, Global.cdeLine.CdeLigne_CodeOF, -1);

            DbTools.ReadServer_Process(Processs, Global.dossier.DossierID);

            DbTools.ReadServer_CountFabResult(fabResultRessCounts, Global.cdeLine.CdeLigne_CodeOF);

            tvTotCard.setText(Fabs.size() + "/" + Carte_A_Fab);
            if (Fabs.size() < Carte_A_Fab) {
                tvTotCard.setTextColor(0xFFFF8800);
            } else if (Fabs.size() == Carte_A_Fab) {
                tvTotCard.setTextColor(0xFF33FF00);
            } else {
                tvTotCard.setTextColor(0xFFFF3300);
            }

            FabGammeActivity.this.runOnUiThread(new Runnable() {
                public void run() {
                    lf2l.clear();
                    int i = 1;
                    for (dProcess wprocess : Processs) {

                        int CountOK = 0;
                        int CountNOK = 0;
                        int CountNT = 0;

                        for (FabResultResCount fabResultResCount : fabResultRessCounts) {
                            if (fabResultResCount.FabResult_ProcessID == wprocess.ProcessID)
                                if (fabResultResCount.FabResult_Result == 1)
                                    CountOK++;
                                else if (fabResultResCount.FabResult_Result > 1)
                                    CountNOK++;
                                else
                                {
                                    CountNT++;
                                    System.out.println("fabResultResCount.FabResult_Result " + fabResultResCount.FabResult_Result);
                                }
                        }
                        String wAff =  "" +  CountOK + " / " + (CountNOK) + " / " + CountNT;

                        //OK = 1 NON = 2

                        HashMap<String, String> item;
                        item = new HashMap<String, String>();
                        item.put("col1", String.valueOf(i++));
                        item.put("col2", wprocess.Process_Nom);
                        item.put("col3", "" + CountOK);
                        item.put("col4", "" + CountNOK);
                        item.put("col5", "" +  CountNT);

                        lf2l.add(item);
                    }
                    System.out.println("lf2l " + lf2l.size());
                    lfEntree.refreshDrawableState();
                    lfEntree.setAdapter(sa);

                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }
    }




}
