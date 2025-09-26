package com.snse.snse_sfao;

import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.Fab;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;


public class FabGammeCardsActivity extends AppCompatActivity  {



    TextView tvTitle, tvTitle2;
    ListView lfEntree, lfEnt;
    LinearLayout llHeader;


    ArrayList<Fab> Fabs = new ArrayList<>();

    ArrayList<HashMap<String, String>> lf2lEnt = new ArrayList<HashMap<String, String>>();
    ArrayList<HashMap<String, String>> lf2l = new ArrayList<HashMap<String, String>>();

    private SimpleAdapter saEnt;
    private SimpleAdapter sa;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_fabgamme_cards);


        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant);




        llHeader = findViewById(R.id.llHeader);

        HashMap<String, String> item;
        item = new HashMap<String, String>();
        item.put("col1", "ID");
        item.put("col2", "Carte");
        item.put("col3", "OK / NOK");
        lf2lEnt.add(item);

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent3colsb,
                new String[]{"col1", "col2", "col3"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC});
        lfEnt = (ListView) findViewById(R.id.lfEnt);

        lfEnt.setAdapter(saEnt);
        lfEnt.setFocusable(false);

        lfEntree = (ListView) findViewById(R.id.lfEntree);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det3colsb,
                new String[]{"col1", "col2", "col3", "col4"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.BtnD});
        lfEntree.setAdapter(sa);
        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id) {

                System.out.println("onItemClick " );
                Global.CardID = Fabs.get(position).Fab_CarteID;
                Global.CardIDMem = "";




                Intent intent = new Intent(getApplicationContext(), FabGammeDetActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });
    }


    @Override
    public void onResume() {
        super.onResume();
        try {
            DbTools.ReadServer_Fab(Fabs, Global.cdeLine.CdeLigne_CodeOF, Global.dprocess.ProcessID);
            LoadTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void LoadTable() {
        FabGammeCardsActivity.this.runOnUiThread(new Runnable() {
            public void run() {
                lf2l.clear();
                int i = 1;
                System.out.println("Fabs " + Fabs.size());
                for (Fab fab : Fabs) {

                    String wString  = "";

                    if (fab.ResultCount== 1)
                    {
                        wString  = "OK";
                    }
                    else if (fab.ResultCount > 1)
                    {
                        wString  = "NOK";
                    }

                    HashMap<String, String> item;
                    item = new HashMap<String, String>();
                    item.put("col1", String.valueOf(i++));
                    item.put("col2", fab.Fab_CarteID);
                    item.put("col3", wString);
                    item.put("col4", wString);
                    lf2l.add(item);
                }
                lfEntree.refreshDrawableState();
                lfEntree.setAdapter(sa);

            }
        });

    }

    public void SupprClick(View view) {

        System.out.println("SupprClick " );

    }

    public void LigneClick(View view) {

        System.out.println("LigneClick " );

    }



}
