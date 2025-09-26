package com.snse.snse_sfao;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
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


public class ScanActivity extends AppCompatActivity implements View.OnFocusChangeListener {

    TextView tvTitle, tvTitle2, tvTotCard;
    ListView lfEntree, lfEnt;
    EditText etCard;
    LinearLayout llHeader;


    Button buttonGen;

    ArrayList<Fab> Fabs = new ArrayList<>();
    ArrayList<HashMap<String, String>> lf2lEnt = new ArrayList<HashMap<String, String>>();
    ArrayList<HashMap<String, String>> lf2l = new ArrayList<HashMap<String, String>>();
    boolean OnLoadCdeHeader = false;
    int Carte_A_Fab = 0;
    private SimpleAdapter saEnt;
    private SimpleAdapter sa;
    ToneGenerator toneGen1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);
        toneGen1 = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant);

        tvTotCard = findViewById(R.id.tvTotCard);
        Carte_A_Fab = Global.dossier.Dossier_Qte;
        tvTotCard.setText("xx/" + Carte_A_Fab);



        buttonGen = findViewById(R.id.buttonGen);

        llHeader = findViewById(R.id.llHeader);

        etCard = findViewById(R.id.etCard);
        etCard.setOnFocusChangeListener(this);
        etCard.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {

                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    boolean Trv = false;
                    int i = 0;
                    for (Fab fab : Fabs) {
                        if (fab.Fab_CarteID.equals(etCard.getText().toString())) {
                            lfEntree.setItemChecked(i, true);
                            Trv = true;
                            llHeader.setBackgroundColor(0xFF660000);
                            break;
                        }
                        i++;
                    }

                    if (!Trv)
                        {
                        buttonGen.setBackgroundColor(Color.RED);
                        llHeader.setBackgroundResource(R.color.colorPrimary);
                        DbTools.AddServer_FAB(Global.cdeLine.CdeLigne_CodeOF, etCard.getText().toString());
                        int iFabId = DbTools.gLast_id;
                        String Fab_CodeOF = Global.cdeLine.CdeLigne_CodeOF;
                        String Fab_CarteID = etCard.getText().toString();
                        int iResultCount = 0;
                        Fab fab = new Fab(iFabId, Fab_CodeOF, Fab_CarteID, iResultCount);
                        Fabs.add(fab);
                        etCard.setText("");
                        LoadTable();
                        }
                    return false;
                }
                return false;
            }
        });
        HashMap<String, String> item;
        item = new HashMap<String, String>();
        item.put("col1", "ID");
        item.put("col2", "Carte");
        item.put("col3", "");
        lf2lEnt.add(item);
        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent3cols,
                new String[]{"col1", "col2", "col3"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setOnFocusChangeListener(this);
        lfEnt.setAdapter(saEnt);
        lfEnt.setFocusable(false);
        lfEntree = (ListView) findViewById(R.id.lfEntree);
        lfEntree.setOnFocusChangeListener(this);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det3cols,
                new String[]{"col1", "col2", "col3", "col4"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.BtnD});
        lfEntree.setAdapter(sa);


        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id) {
                int iCde = position;
                System.out.println("onItemClick ");
            }
        });

        new Thread(() -> {
            int oldId = -1;
            while (true) {
                View newView= this.getCurrentFocus();
                if (newView!= null && newView.getId() != oldId) {
                    oldId = newView.getId();
                    String idName = "";
                    try {
                        idName = getResources().getResourceEntryName(newView.getId());
                    } catch (Resources.NotFoundException e) {
                        idName = String.valueOf(newView.getId());
                    }
                    if (!idName.equals("etCard"))
                        {
                            ScanActivity.this.runOnUiThread(new Runnable() {
                                public void run() {
                                    etCard.requestFocus();
                                }
                            });
                        }
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            DbTools.ReadServer_Fab(Fabs, Global.cdeLine.CdeLigne_CodeOF, -1);
            LoadTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void LoadTable() {
        tvTotCard.setText(Fabs.size() + "/" + Carte_A_Fab);
        if (Fabs.size() < Carte_A_Fab) {
            tvTotCard.setTextColor(0xFFFF8800);
        } else if (Fabs.size() == Carte_A_Fab) {
            tvTotCard.setTextColor(0xFF33FF00);
        }
        else {
            tvTotCard.setTextColor(0xFFFF3300);
        }

        ScanActivity.this.runOnUiThread(new Runnable() {
            public void run() {
                lf2l.clear();
                int i = 1;
                System.out.println("Fabs " + Fabs.size());
                for (Fab fab : Fabs) {

                    String wString  = "";
                    if (fab.ResultCount == 0)
                        wString  = "Suppr.";

                    HashMap<String, String> item;
                    item = new HashMap<String, String>();
                    item.put("col1", String.valueOf(i++));
                    item.put("col2", fab.Fab_CarteID);
                    item.put("col3", "");
                    item.put("col4", wString);
                    lf2l.add(item);
                }
                lfEntree.refreshDrawableState();
                lfEntree.setAdapter(sa);

            }
        });

    }

    public void SupprClick(View view) {

        LinearLayout parentLO = (LinearLayout) view.getParent();
        LinearLayout parentRow = (LinearLayout) parentLO.getParent();
        TextView IDView = (TextView) parentRow.findViewById(R.id.ColA);

        String ID = IDView.getText().toString();
        int iID = Integer.parseInt(ID) - 1;

        Fab fab = Fabs.get(iID);
        if (fab.ResultCount == 0)
        {
            buttonGen.setBackgroundColor(Color.RED);

            System.out.println("SupprClick " + fab.Fab_CarteID);
            DbTools.DeleteServer_FAB(fab.FabId);
            onResume();
        }


    }

    public void LigneClick(View view) {
    }

    public void GenClick(View view)
        {
        Toast.makeText(ScanActivity.this, "Génération Lancée", Toast.LENGTH_LONG).show();
        System.out.println(">GenServer_FabResult");
        DbTools.GenServer_FabResult(Global.cdeLine.CdeLigne_CodeOF);
        System.out.println("<GenServer_FabResult");
        Toast.makeText(ScanActivity.this, "Génération OK", Toast.LENGTH_LONG).show();
            finish();


        }
}
