package com.snse.snse_sfao;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.SimpleAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import com.snse.snse_sfao.Data.ArtFourn;
import com.snse.snse_sfao.Data.ArtStock;
import com.snse.snse_sfao.Data.ArtStockMvt;
import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.Fournisseur;
import com.snse.snse_sfao.Data.ParamsFams;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class PrepaDetActivity extends AppCompatActivity implements View.OnFocusChangeListener {

    Button showPopupBtn, closePopupBtn;
    PopupWindow popupWindow;
    ConstraintLayout constraintLayout;

    TextView tvTitle, tvTitle2,  tvRec, tvPoint, etPol, etLib, etMtS, etFabRem, tvAddPoint, tvLigne;
    EditText etQte, etRem;
    EditText etFeeder;

    ListView lfDet, lfEnt;
    ArrayList<HashMap<String, String>> lf2l = new ArrayList<HashMap<String, String>>();
    ArrayList<HashMap<String, String>> lf2lEnt = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter sa;
    private SimpleAdapter saEnt;

    ListView lf2Det2, lf2Ent2;
    ArrayList<HashMap<String, String>> lf2l2 = new ArrayList<HashMap<String, String>>();
    ArrayList<HashMap<String, String>> lf2lEnt2 = new ArrayList<HashMap<String, String>>();
    private SimpleAdapter sa2;
    private SimpleAdapter saEnt2;

    private ArrayList<Fournisseur> Fournisseurs = new ArrayList<>();
    private ArrayList<ArtFourn> ArtFourns = new ArrayList<>();
    public static ArrayList<ArtStock> ArtStocks = new ArrayList<>();
    public static ArrayList<ArtStockMvt> ArtStockMvts = new ArrayList<>();


    public static ArrayList<Stock> Stocks = new ArrayList<>();



    public class Stock {
        private int StkID;
        private String Point;
        private int Stk;
        ;

        Stock(int StkID, String Point, int Stk) {
            this.Point = Point;
            this.Stk = Stk;
            this.StkID = StkID;

        }

        public int getStkID() {
            return StkID;
        }

        public String getPoint() {
            return Point;
        }

        public int getStk() {
            return Stk;
        }

    }

    public static ArrayList<Mvt> Mvts = new ArrayList<>();

    public class Mvt {
        private int index;
        private String Type;
        private String Ori;
        private String Date;
        private String Lib;
        private int Qte;


        Mvt(int index, String Type, String Ori, String Date, String Lib, int Qte) {
            this.Type = Type;
            this.Ori = Ori;
            this.Date = Date;
            this.Lib = Lib;
            this.Qte = Qte;
            this.index = index;
        }

        public int getindex() {
            return index;
        }

        public String getType() {
            return Type;
        }

        public String getOri() {
            return Ori;
        }

        public String getDate() {
            return Date;
        }

        public String getLib() {
            return Lib;
        }

        public int getQte() {
            return Qte;
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prepa_det);

        tvLigne = findViewById(R.id.tvLigne);

        constraintLayout = findViewById(R.id.constraintLayout);

        DbTools.ReadServer_ParamsFamsAll();

        int FeederStock_Qte = 0;
        Global.Feeders =  DbTools.ReadServer_FeederStock_From_ArticleID(Global.importHA.ArticleID, FeederStock_Qte);



        final Spinner spFeeder = (Spinner) findViewById(R.id.spFeeder);
        List<String> spFeederArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsFeeder) {
            spFeederArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspFeederArray = new ArrayAdapter<String>(PrepaDetActivity.this, R.layout.spinner_item, spFeederArray);
        adaptersspFeederArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFeeder.setAdapter(adaptersspFeederArray);
        spFeeder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        etFeeder = findViewById(R.id.etFeeder);
        etFeeder.setOnFocusChangeListener(this);
        etFeeder.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    System.out.println("onKey Enter");
                    int Selection = 0;
                    for (String sFeeder :  spFeederArray) {
                        if (sFeeder.contains(etFeeder.getText()))
                        {
                            spFeeder.setSelection(Selection);
                            break;
                        }
                        Selection++;
                    }



                    return false;
                }
                return false;
            }
        });

        tvTitle = findViewById(R.id.tvTitle);

        tvTitle2 = findViewById(R.id.tvTitle2);





        tvRec = findViewById(R.id.tvRec);

        tvPoint = findViewById(R.id.tvPoint);
        etQte = findViewById(R.id.etQte);
        etRem = findViewById(R.id.etRem);



        etPol = findViewById(R.id.etPol);
        etLib = findViewById(R.id.etLib);
        etMtS = findViewById(R.id.etMtS);

        etFabRem = findViewById(R.id.etFabRem);






        tvAddPoint = findViewById(R.id.tvAddPoint);
        /*
        tvAddPoint.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                Global.ArticleID = Global.importHA.ArticleID;

                Intent intent = new Intent(getApplicationContext(), CrtStockPointActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);


            }
        });
*/


        Button Validation = (Button) findViewById(R.id.Validation);
        Validation.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                if (tvPoint.getText().toString().isEmpty())
                    {
                    Global.DisplayError(PrepaDetActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                    }

                if (etQte.getText().toString().isEmpty())
                    {
                    Global.DisplayError(PrepaDetActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                    }
                int iQte = Integer.parseInt(etQte.getText().toString())* -1;
                String wRem = "PREPARATION\n" + etRem.getText().toString();

                Date DateNow = new Date(System.currentTimeMillis());
                DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                String sDateNow = dateFormat.format(DateNow);

                String wOri = Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + "/" + Global.importHA.LIGNE + " [" + spFeeder.getSelectedItem() + "]";
                DbTools.AddServer_ArtStockMvts(  Global.ArtStockID,  50,   wOri ,  sDateNow, wRem , iQte);

                int feederID = 0;
                for (ParamsFams paramsFams : DbTools.paramsFamsFeeder) {
                    if (paramsFams.ValueText.equals(spFeeder.getSelectedItem() ))
                    {
                        feederID = paramsFams.ParamID;
                        break;
                    }
                }
                DbTools.AddServer_FeederStock(feederID, Global.ArtStockID, (iQte* -1));
                RefreshScreen();
            }
        });

        HashMap<String, String> item;
        item = new HashMap<String, String>();
        item.put("col1", Global.Feeders);
        item.put("col2", "Stock");

        lf2lEnt.add(item);

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent2cols,
                new String[]{"col1", "col2"},
                new int[]{R.id.ColA, R.id.ColB});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);

        lfDet = (ListView) findViewById(R.id.lfDet);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det2cols,
                new String[]{"col1", "col2"},
                new int[]{R.id.ColA, R.id.ColB});
        lfDet.setAdapter(sa);
        lfDet.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position,
                                    long id) {

                final Stock stock = Stocks.get(position);
                if (stock.Point.equals("Commande")) {
                    Global.ArticleID = Global.importHA.ArticleID;

                    Intent intent = new Intent(getApplicationContext(), CrtStockPointActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                } else {
                    Global.ArtStockID = stock.StkID;
                    tvPoint.setText(stock.Point);

                    etQte.setText(String.valueOf(stock.Stk));
                    DbTools.ReadServer_ArtStockMvts(ArtStockMvts, Global.ArtStockID);

                    Mvts.clear();
                    for (ArtStockMvt artStockMvt : ArtStockMvts) {
                        String paramsFamsValue = DbTools.getTypeMvts(artStockMvt.ArtStockMvt_ParamStock_TYPEMVTID);

                        Date date = null;
                        try {
                            date = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(artStockMvt.ArtStockMvt_Date);
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yy HH:mm");
                        String dateF = dateFormat.format(date);

                        Mvt mvt = new Mvt(artStockMvt.ArtStockMvtID, paramsFamsValue, artStockMvt.ArtStockMvt_Origine, dateF, artStockMvt.ArtStockMvt_Libelle, artStockMvt.ArtStockMvt_Qte);
                        Mvts.add(mvt);

                    }
                    lf2l2.clear();
                    for (Mvt mvt : Mvts) {
                        HashMap<String, String> item;
                        item = new HashMap<String, String>();
                        item.put("col1", mvt.Type + " " + mvt.Ori + " " + mvt.Date + " " + mvt.Lib);
                        item.put("col2", String.valueOf(mvt.Qte));
                        lf2l2.add(item);
                    }
                    System.out.println("lf2l2 " + lf2l2.size());
                    lf2Det2.setAdapter(sa2);


                }


            }
        });

//****************************
        HashMap<String, String> item2;
        item2 = new HashMap<String, String>();
        item2.put("col1", "Mouvement");
        item2.put("col2", "Qte");
        lf2lEnt2.add(item2);

        saEnt2 = new SimpleAdapter(this, lf2lEnt2,
                R.layout.ent2cols,
                new String[]{"col1", "col2"},
                new int[]{R.id.ColA, R.id.ColB});
        lf2Ent2 = (ListView) findViewById(R.id.lf2Ent2);
        lf2Ent2.setAdapter(saEnt2);

        lf2Det2 = (ListView) findViewById(R.id.lf2Det2);
        sa2 = new SimpleAdapter(this, lf2l2,
                R.layout.det2cols,
                new String[]{"col1", "col2"},
                new int[]{R.id.ColA, R.id.ColB});

        lf2Det2.setAdapter(sa2);
        lf2Det2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position,
                                    long id) {
                int iCde = position;
            }
        });


    }

    @Override
    public void onResume() {
        super.onResume();

        System.out.println("§§&& onResume");

        RefreshScreen();
    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {

    }

    void RefreshScreen()
    {
        tvLigne.setText(" : "+ Global.importHA.LIGNE );

        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " " + Global.importHA.LIGNE + " / " + Global.importHA.REF_FABRICANT + " / " + Global.importHA.FOURNISSEUR + " / " + Global.importHA.REF_FOURNISSEUR );
        tvRec.setText(String.valueOf(Global.importHA.QTE_NECESSAIRE));
        tvPoint.setText("");
        etQte.setText("");
        etRem.setText("");

        etPol.setText(DbTools.getparamsFamsPOLARITE(Global.importHA.POLARISE));
        etLib.setText(Global.importHA.LIBRAIRIE);
        etMtS.setText(Global.importHA.MONTESUR);
        etFabRem.setText(Global.importHA.COMMENTAIREFAB);


        try {
            DbTools.ReadServer_Fournisseurs(Fournisseurs);
            int FournisseurID = -1;
            for (Fournisseur fournisseur : Fournisseurs) {
                if (fournisseur.Fournisseur_Nom.equals(Global.importHA.FOURNISSEUR)) {
                    FournisseurID = fournisseur.FournisseurID;
                    break;
                }
            }
            DbTools.ReadServer_ArtFourns2(ArtFourns, FournisseurID);

            Global.ArtFourn_ArticleID = -1;

            for (ArtFourn artFourn : ArtFourns) {
                if (artFourn.ArtFourn_Ref.equals(Global.importHA.REF_FOURNISSEUR)) {
                    Global.ArtFourn_ArticleID = artFourn.ArtFourn_ArticleID;
                    break;
                }
            }

            System.out.println("Global.ArtFourn_ArticleID " + Global.ArtFourn_ArticleID);
            System.out.println("Global.importHA.ArticleID " + Global.importHA.ArticleID);
            Stocks.clear();
            DbTools.ReadServer_ArtStocks(ArtStocks, Global.importHA.ArticleID);
            for (ArtStock artStock : ArtStocks) {
                String wparamsFamsTYPEID = DbTools.getparamsFamsTYPEID(artStock.ArtStock_ParamStock_TYPEID);
                String wparamsFamsTAILLEID = DbTools.getparamsFamsTAILLEID(artStock.ArtStock_ParamStock_TAILLEID);
                String wparamsFamsPASXID = DbTools.getparamsFamsPASXID(artStock.ArtStock_ParamStock_PASXID);
                String wparamsFamsPASYID = DbTools.getparamsFamsPASYID(artStock.ArtStock_ParamStock_PASYID);
                String wparamsFamsPOLARITE = DbTools.getparamsFamsPOLARITE(artStock.ArtStock_ParamStock_POLARITEID);
                String wparamsFamsEmb = DbTools.getparamsFamsEmb(artStock.ArtStock_ParamEmbID);
                String wparamsFamsRay = DbTools.getparamsFamsRay(artStock.ArtStock_ParamRayID);
                String paramsFamsValue = wparamsFamsTYPEID + "_" +
                        wparamsFamsTAILLEID + "_" +
                        wparamsFamsPASXID + "_" +
                        wparamsFamsPASYID + "_" +
                        wparamsFamsPOLARITE + "_" +
                        wparamsFamsEmb + "_" +
                        wparamsFamsRay + "_" +
                        artStock.ArtStock_NoEmbID;

                int iStock_VAL = 0;
                iStock_VAL = DbTools.ReadServer_ArtStockGet(artStock.ArtStockID);

                Stocks.add(new Stock(artStock.ArtStockID, paramsFamsValue, iStock_VAL));

            }



            PrepaDetActivity.this.runOnUiThread(new Runnable() {
                public void run() {
                    lf2l.clear();


                    for (Stock stock : Stocks) {

                        System.out.println("§§&& onResume stock.Point " + stock.Point);

                        HashMap<String, String> item;
                        item = new HashMap<String, String>();
                        item.put("col1", stock.Point);
                        item.put("col2", String.valueOf(stock.Stk));
                        lf2l.add(item);
                    }

                    lfDet.setAdapter(sa);

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void moinsClick(View view)
    {
        if (Global.importHA_iCde > 0)
        {
            Global.importHA_iCde--;
            System.out.println("DbTools.ImportHAs.size()) " + DbTools.ImportHAs.size());
            Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);
            RefreshScreen();
        }
    }



    public void plusClick(View view)
    {
        if (Global.importHA_iCde <DbTools.ImportHAs.size() -1)
        {
            Global.importHA_iCde++;
            System.out.println("DbTools.ImportHAs.size()) " + DbTools.ImportHAs.size());
            Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);
            RefreshScreen();
        }
    }
}
