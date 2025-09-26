package com.snse.snse_sfao;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import com.snse.snse_sfao.Data.ArtStock;
import com.snse.snse_sfao.Data.CdeLine;
import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.FabResultResCount;
import com.snse.snse_sfao.Data.FeederStock;
import com.snse.snse_sfao.Data.ParamsFams;
import com.snse.snse_sfao.Data.dProcess;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;

public class VidMacActivity extends AppCompatActivity implements View.OnFocusChangeListener{

    TextView tvTitle, tvTitle2;
    ListView lfEntree, lfEnt;
    EditText etQte;
    EditText etFeeder;

    Spinner spptStock;
    List<String> spptStockArray = new ArrayList<String>();
    List<Number> spptStockArrayID = new ArrayList<Number>();


     ArrayList<FeederStock> FeederStocks = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsFeeder = new ArrayList<>();
    public static ArrayList<ArtStock> ArtStocks = new ArrayList<>();

    ArrayList<HashMap<String, String>> lf2lEnt = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter saEnt;

    ArrayList<HashMap<String, String>> lf2l = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter sa;

    boolean OnLoadCdeHeader = false;

    int Carte_A_Fab = 0;
    Button BtnSave, BtnAdd;

    String libsave = "";
    int TMPArtStockID = 0;

    int FeederStock_Qte = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vidmac);

        DbTools.ReadServer_ParamsFamsAll();

        etQte = findViewById(R.id.etQte);
        final Button BtnSave = (Button) findViewById(R.id.BtnSave);
        BtnSave.setVisibility(View.INVISIBLE);
        final ToneGenerator toneGen1 = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);

        final Button BtnAdd = (Button) findViewById(R.id.BtnAdd);
        BtnAdd.setVisibility(View.INVISIBLE);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant);

        spptStock = findViewById(R.id.spptStock);
        spptStock.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });



        DbTools.ReadServer_ParamsFams(paramsFamsFeeder, "Feeder");
        DbTools.ReadServer_ArtStocksAll(ArtStocks);


        HashMap<String, String> item;
        item = new HashMap<String, String>();
        item.put("col1", "ID");
        item.put("col2", "Feeder");
        item.put("col3", "Point de stock");
        item.put("col4", "Qte");
        lf2lEnt.add(item);

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent4colsb,
                new String[]{"col1", "col2", "col3", "col4"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});

        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);
        lfEnt.setFocusable(false);

        lfEntree = (ListView) findViewById(R.id.lfEntree);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det4colsb,
                new String[]{"col1", "col2", "col3", "col4"},
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});
        lfEntree.setAdapter(sa);

        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id)
            {
                int iPos = position;
                HashMap<String, String> item = lf2l.get(iPos);
                Global.Feeders = item.get("col1").toString() + ") " + item.get("col2").toString() + " = " +  item.get("col4").toString() ;
                Global.feederStocksSave = FeederStocks.get(iPos);

                Intent intent = new Intent(getApplicationContext(), VidMacDetActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);


            }
        });


        etFeeder = findViewById(R.id.etFeeder);
        etFeeder.setOnFocusChangeListener(this);
        etFeeder.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {

                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    System.out.println("onKey Enter");
                    readLine(etFeeder.getText().toString());
                    return false;
                }
                return false;
            }
        });


    }

    @Override
    public void onResume() {
        super.onResume();
        readLine("");



    }
    @Override
    public void onFocusChange(View v, boolean hasFocus) {

    }


    public void AddonClick(View view) {
        Global.ArticleID = TMPArtStockID;
        Intent intent = new Intent(getApplicationContext(), CrtStockPointActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
    }

    void readLine(String Ref) {
        try {
            DbTools.ReadServer_FeederStock(FeederStocks);
            VidMacActivity.this.runOnUiThread(new Runnable() {
                public void run() {
                    lf2l.clear();
                    int i = 1;
                    System.out.println("FeederStocks " + FeederStocks.size());
                    for (FeederStock feederStock : FeederStocks) {

                        String sFeeder = "";
                        for (ParamsFams paramsFams : DbTools.paramsFamsFeeder) {
                            if (paramsFams.ParamID == feederStock.FeederStock_FeederID)
                            {
                                sFeeder = paramsFams.ValueText;
                                break;
                            }
                        }



                            String artStocklib = "";
                            String artlib = "";


                            for (ArtStock artStock : ArtStocks) {
                                System.out.println("artStock.ArtStockID " + artStock.ArtStockID + " " + feederStock.FeederStock_FeederID);

                                if (artStock.ArtStockID == feederStock.FeederStock_ArtStockID)
                                {
                                    String wparamsFamsTYPEID = DbTools.getparamsFamsTYPEID(artStock.ArtStock_ParamStock_TYPEID);
                                    String wparamsFamsTAILLEID = DbTools.getparamsFamsTAILLEID(artStock.ArtStock_ParamStock_TAILLEID);
                                    String wparamsFamsPASXID = DbTools.getparamsFamsPASXID(artStock.ArtStock_ParamStock_PASXID);
                                    String wparamsFamsPASYID = DbTools.getparamsFamsPASYID(artStock.ArtStock_ParamStock_PASYID);
                                    String wparamsFamsPOLARITE = DbTools.getparamsFamsPOLARITE(artStock.ArtStock_ParamStock_POLARITEID);
                                    String wparamsFamsEmb = DbTools.getparamsFamsEmb(artStock.ArtStock_ParamEmbID);
                                    String wparamsFamsRay = DbTools.getparamsFamsRay(artStock.ArtStock_ParamRayID);
                                    artStocklib = wparamsFamsTYPEID + "_" +
                                            wparamsFamsTAILLEID + "_" +
                                            wparamsFamsPASXID + "_" +
                                            wparamsFamsPASYID + "_" +
                                            wparamsFamsPOLARITE + "_" +
                                            wparamsFamsEmb + "_" +
                                            wparamsFamsRay + "_" +
                                            artStock.ArtStock_NoEmbID;

                                    artlib = artStock.Article_PKU;
                                    break;
                                }
                            }

                        if (Ref.isEmpty() || sFeeder.contains(Ref) || artlib.contains(Ref))
                        {
                            HashMap<String, String> item;
                            item = new HashMap<String, String>();
                            item.put("col1", String.valueOf(i++));
                            item.put("col2", sFeeder + " " + artlib);
                            item.put("col3", artStocklib);
                            item.put("col4", String.valueOf(feederStock.FeederStock_Qte));
                            lf2l.add(item);
                        }
                    }
                    System.out.println("lf2l " + lf2l.size());
                    lfEntree.refreshDrawableState();
                    lfEntree.setAdapter(sa);
                }
            });
            BtnSave.setVisibility(View.INVISIBLE);
            BtnAdd.setVisibility(View.INVISIBLE);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}

